#!/usr/bin/env python3
"""
Ozon swagger 俄文翻译引擎。

从 stdin 读入 JSON: {"texts": ["俄文1", "俄文2", ...]}
向 stdout 输出 JSON: {"translations": {"原文1": "译文1", ...}}

支持的引擎：
  --engine local     本地 NLLB-200 模型（直译 ru->zh，无配额限制，需下载模型）
  --engine mymemory  免费 API（每天 5 万字符，需 --email）
  --engine echo      不翻译，原样返回（用于测试流程）

用法：
  echo '{"texts":["Привет"]}' | python3 translate.py --engine local --model /tmp/nllb
"""

import argparse
import json
import os
import re
import sys
import time
import urllib.parse
import urllib.request

# ---------------------------------------------------------------- 运行时路径

def setup_paths():
    """把本地安装的依赖目录加入 sys.path（离线安装的 transformers/torch 在 /tmp/pylibs）。"""
    extra = os.environ.get("TRANSLATE_PYLIBS", "/tmp/pylibs")
    if os.path.isdir(extra) and extra not in sys.path:
        sys.path.insert(0, extra)


# ---------------------------------------------------------------- 通用

BATCH_MAX_CHARS = 800


def batches(texts, max_chars=BATCH_MAX_CHARS):
    """把文本按总字符数切批。"""
    cur, size = [], 0
    for t in texts:
        if cur and size + len(t) > max_chars:
            yield cur
            cur, size = [], 0
        cur.append(t)
        size += len(t)
    if cur:
        yield cur


def clean(translated):
    """清理模型输出：去掉 NLLB 的 lang_code 前缀、多余空白。"""
    if translated is None:
        return ""
    s = translated.strip()
    s = re.sub(r"^(zho_Hans|rus_Cyrl|zh|ru)\s+", "", s)
    return s


# ---------------------------------------------------------------- 本地 NLLB

class NllbEngine:
    """facebook/nllb-200-distilled-600M，支持 rus_Cyrl -> zho_Hans 直译。"""

    SRC = "rus_Cyrl"
    TGT = "zho_Hans"

    def __init__(self, model_dir, num_beams=1, threads=None):
        setup_paths()
        import torch
        from transformers import AutoModelForSeq2SeqLM, AutoTokenizer

        self.torch = torch
        self.num_beams = num_beams
        # CPU 上并行：torch 内部线程 + 批次内多段
        if threads:
            torch.set_num_threads(threads)
        print(f"[nllb] 加载模型 {model_dir} ...", file=sys.stderr, flush=True)
        self.tokenizer = AutoTokenizer.from_pretrained(model_dir, src_lang=self.SRC)
        self.model = AutoModelForSeq2SeqLM.from_pretrained(model_dir)
        self.model.eval()
        # CPU 上 bf16/fp16 支持不稳定，用 fp32
        self.model.to(torch.float32)
        self.tgt_id = self.tokenizer.convert_tokens_to_ids(self.TGT)
        print("[nllb] 模型就绪", file=sys.stderr, flush=True)

    MAX_BATCH_CHARS = 3000

    def translate_batch(self, texts):
        """分批翻译：短文本打包成批一次推理（快），长文本按句切分单独处理（防截断）。"""
        results = [None] * len(texts)
        # 把短文本聚成小批，一次 forward
        # 布尔句式单独处理，避免打包后句式被破坏
        short_idx = [i for i, t in enumerate(texts)
                     if 0 < len(t) <= 400 and not self.BOOL_IF.match(t.strip())
                     and not self.BOOL_TO.match(t.strip())]
        for start in range(0, len(short_idx), 8):
            idxs = short_idx[start:start + 8]
            chunks = [texts[i] for i in idxs]
            translated = self._translate_many(chunks)
            for i, zh in zip(idxs, translated):
                results[i] = zh
        # 长文本：按句切分后逐段
        for i, t in enumerate(texts):
            if results[i] is None:
                results[i] = self._translate_one(t) if t.strip() else ""
        return results

    def _translate_many(self, texts):
        """把多条文本打包进一个 batch 一次推理。"""
        enc = self.tokenizer(texts, return_tensors="pt", padding=True, truncation=True, max_length=512)
        with self.torch.no_grad():
            out = self.model.generate(
                **enc,
                forced_bos_token_id=self.tgt_id,
                max_new_tokens=512,
                num_beams=self.num_beams,
            )
        return [clean(self.tokenizer.decode(o, skip_special_tokens=True)) for o in out]

    # 单条文本翻译上限：超过这个长度的只翻前面部分（首页长文档动辄 46 万字符，全翻要几小时且价值低）
    MAX_TEXT_CHARS = 6000

    # 超过这个长度的文本直接跳过（多为 API 首页介绍，价值低但耗时极大）
    SKIP_OVER = 3000

    # 布尔字段的固定句式：`true`, если ... / `true`, чтобы ...
    # 这类文本占 216 条且高度模式化，神经网络容易翻出口语化结果，
    # 所以只翻条件部分，再套固定模板，结果稳定可控。
    # 注意：Java 侧 TextProtector 会把 `true` 保护成占位符 ZZX10xXZZ，
    # 所以这里要同时接受反引号形式和占位符形式。
    _BOOL_VALUE = r"(?:`(true|false)`|(ZZX\d+XZZ))"
    BOOL_IF = re.compile(r"^" + _BOOL_VALUE + r",\s*если\s+(.+)$", re.S)
    BOOL_TO = re.compile(r"^" + _BOOL_VALUE + r",\s*чтобы\s+(.+)$", re.S)

    def _translate_bool(self, text):
        stripped = text.strip()
        m = self.BOOL_IF.match(stripped)
        if m:
            value, condition = self._pick_value(m), self._clean_tail(m.group(3))
            return f"如果{self._translate_pieces(condition)}，则为 {self._value_token(value)}"
        m = self.BOOL_TO.match(stripped)
        if m:
            value, action = self._pick_value(m), self._clean_tail(m.group(3))
            return f"要{self._translate_pieces(action)}，请传 {self._value_token(value)}"
        return None

    @staticmethod
    def _pick_value(match):
        """组1 是反引号内的 true/false，组2 是占位符形式。"""
        return match.group(1) if match.group(1) is not None else match.group(2)

    @staticmethod
    def _value_token(value):
        """输入可能是 `true`，也可能是占位符；统一输出反引号形式（Java 侧会正确处理）。"""
        if value.startswith("ZZX"):
            return value
        return f"`{value}`"

    @staticmethod
    def _clean_tail(text):
        """去掉条件部分末尾的句号和空白，避免译文出现"。。"或多余标点。"""
        return text.strip().rstrip(".").strip()

    def _translate_pieces(self, text):
        return "".join(self._translate_piece(p) for p in self._split(text, 400) if p.strip()).strip()

    def _translate_one(self, text):
        if not text.strip():
            return ""
        if len(text) > self.SKIP_OVER:
            # 返回空串，Java 侧会保留原文（不算作已翻译）
            return ""
        # 布尔句式走固定模板
        bool_result = self._translate_bool(text)
        if bool_result is not None:
            return bool_result
        truncated = len(text) > self.MAX_TEXT_CHARS
        body = text[:self.MAX_TEXT_CHARS] if truncated else text
        # 切断处可能在句子中间，回退到最近的句号
        if truncated:
            cut = max(body.rfind("。"), body.rfind(". "), body.rfind("\n"))
            if cut > self.MAX_TEXT_CHARS // 2:
                body = body[:cut + 1]
        pieces = self._split(body, 400)
        out = " ".join(self._translate_piece(p) for p in pieces if p.strip()).strip()
        if truncated:
            out += f" [...原文共 {len(text):,} 字符，仅翻译前 {len(body):,} 字符]"
        return out

    def _translate_piece(self, text):
        enc = self.tokenizer(text, return_tensors="pt", truncation=True, max_length=512)
        with self.torch.no_grad():
            out = self.model.generate(
                **enc,
                forced_bos_token_id=self.tgt_id,
                max_new_tokens=512,
                num_beams=self.num_beams,
            )
        return clean(self.tokenizer.decode(out[0], skip_special_tokens=True))

    @staticmethod
    def _split(text, max_chars):
        """按句子切分，单块不超过 max_chars。"""
        if len(text) <= max_chars:
            return [text]
        # 用句号/感叹号/问号/换行做分隔，保留分隔符
        parts = re.split(r"(?<=[.!?\n])\s*", text)
        chunks, cur = [], ""
        for p in parts:
            if not p:
                continue
            if cur and len(cur) + len(p) > max_chars:
                chunks.append(cur)
                cur = ""
            cur += (" " if cur else "") + p
        if cur:
            chunks.append(cur)
        # 单句仍超长则硬切
        out = []
        for c in chunks:
            if len(c) <= max_chars:
                out.append(c)
            else:
                for i in range(0, len(c), max_chars):
                    out.append(c[i:i + max_chars])
        return out


# ---------------------------------------------------------------- MyMemory

class MyMemoryEngine:
    """免费翻译 API：匿名 5000 字符/天，带 email 50000 字符/天。"""

    URL = "https://api.mymemory.translated.net/get"

    def __init__(self, email=None):
        self.email = email
        self.used = 0

    def translate_batch(self, texts):
        results = []
        for t in texts:
            if self.used + len(t) > (48000 if self.email else 4800):
                raise RuntimeError(
                    f"MyMemory 配额将满（已用 {self.used} 字符）。请分多次运行，或换本地引擎。")
            params = {"q": t, "langpair": "ru|zh-CN"}
            if self.email:
                params["de"] = self.email
            url = self.URL + "?" + urllib.parse.urlencode(params)
            for attempt in range(3):
                try:
                    with urllib.request.urlopen(url, timeout=30) as resp:
                        data = json.loads(resp.read().decode("utf-8"))
                    if data.get("quotaFinished"):
                        raise RuntimeError("MyMemory 配额已用完")
                    results.append(clean(data["responseData"]["translatedText"]))
                    self.used += len(t)
                    break
                except Exception as e:
                    if attempt == 2:
                        raise RuntimeError(f"MyMemory 请求失败: {e}") from e
                    time.sleep(2 ** attempt)
            time.sleep(0.2)
        return results


# ---------------------------------------------------------------- Echo（流程测试）

class EchoEngine:
    def translate_batch(self, texts):
        return ["[译]" + t for t in texts]


# ---------------------------------------------------------------- 常驻模式

def run_server(engine):
    """常驻模式：逐行读 JSONL 请求，逐行写 JSONL 响应，模型只加载一次。"""
    print("[server] ready", file=sys.stderr, flush=True)
    for line in sys.stdin:
        line = line.strip()
        if not line:
            continue
        try:
            request = json.loads(line)
        except json.JSONDecodeError as e:
            print(json.dumps({"error": f"bad request: {e}"}), flush=True)
            continue
        texts = request.get("texts", [])
        try:
            translated = engine.translate_batch(texts)
            print(json.dumps({"translations": translated}, ensure_ascii=False), flush=True)
        except Exception as e:
            print(json.dumps({"error": str(e)}), flush=True)
    print("[server] bye", file=sys.stderr, flush=True)


# ---------------------------------------------------------------- 主流程

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--engine", choices=["local", "mymemory", "echo"], default="local")
    ap.add_argument("--model", default="/tmp/nllb", help="本地 NLLB 模型目录")
    ap.add_argument("--email", default=None, help="MyMemory 提升配额用的邮箱")
    ap.add_argument("--beams", type=int, default=1, help="beam search 宽度（1 最快）")
    ap.add_argument("--threads", type=int, default=8, help="torch CPU 线程数（默认 8）")
    ap.add_argument("--server", action="store_true", help="常驻模式：JSONL 逐行收发，模型只加载一次")
    args = ap.parse_args()

    # 先构造引擎（常驻模式下模型在此加载一次）
    if args.engine == "local":
        engine = NllbEngine(args.model, num_beams=args.beams, threads=args.threads)
    elif args.engine == "mymemory":
        engine = MyMemoryEngine(args.email)
    else:
        engine = EchoEngine()

    if args.server:
        run_server(engine)
        return

    payload = json.load(sys.stdin)
    texts = payload.get("texts", [])
    if not texts:
        json.dump({"translations": []}, sys.stdout, ensure_ascii=False)
        return

    # 按索引返回（用原文当 key 在长文本时会超出 JSON 字段名长度限制）
    result = []
    total = len(texts)
    done = 0
    for i, batch in enumerate(batches(texts), 1):
        translated = engine.translate_batch(batch)
        result.extend(translated)
        done += len(batch)
        print(f"[translate] 批次 {i}: {done}/{total}", file=sys.stderr, flush=True)

    json.dump({"translations": result}, sys.stdout, ensure_ascii=False)


if __name__ == "__main__":
    main()
