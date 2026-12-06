# 翻译工具：俄文 → 中文

把 `swagger.json` 里的俄文描述翻译成中文，生成 `swagger.zh-CN.json`，再用它重新生成 Java 代码。

## 为什么需要这个

Ozon 官方文档 99% 的描述是俄文（4512 条唯一文本，约 115 万字符）。生成的 Javadoc 全是俄文，阅读成本很高。

## 工作方式

```
swagger.json
   │
   ├─①扫描：只挑 description / summary / x-displayName 里的俄文，去重
   │        （schema 名、字段名、枚举值、example 示例一律不动）
   ▼
待翻译清单 ──②查缓存──> translations/zh-CN.json（已翻过的跳过，支持断点续传）
   │
   ▼ ③翻译（本地 NLLB 模型 / MyMemory 免费 API）
translations/zh-CN.json（落盘）
   │
   ▼ ④写回
swagger.zh-CN.json ──> GeneratorMain 生成中文注释的代码
```

## 快速开始

```bash
# 0. 准备本地模型（一次性，约 2.4 GB）
#    模型下载见下方「准备本地模型」

# 1. 只统计，不翻译
java -cp "ozon4j-generator/target/classes:$(cat /tmp/fullcp.txt)" \
  io.github.syttz.ozon4j.generator.translate.TranslateMain --scan

# 2. 先翻 20 条，检查质量
java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain \
  --engine local --model /tmp/nllb --limit 20

# 3. 全量翻译（可重复执行，自动跳过已翻的）
java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain \
  --engine local --model /tmp/nllb

# 4. 用中文版重新生成代码
java -cp ... io.github.syttz.ozon4j.generator.GeneratorMain \
  --input  ozon4j-generator/src/main/resources/swagger.zh-CN.json \
  --output ozon4j-model/src/main/java \
  --package io.github.syttz.ozon4j.model
```

## 参数

| 参数 | 说明 |
| --- | --- |
| `--scan` | 只统计待翻译量 |
| `--engine local\|mymemory\|echo` | 翻译引擎 |
| `--model <dir>` | 本地 NLLB 模型目录，默认 `/tmp/nllb` |
| `--email <addr>` | MyMemory 提升配额（5 千 → 5 万字符/天） |
| `--limit <n>` | 本次最多翻 n 条，用于试跑 |
| `--input/--cache/--output` | 覆盖默认路径 |
| `--python <path>` | Python 解释器，默认 `python3` |

## 引擎对比

| 引擎 | 速度 | 质量 | 配额 | 说明 |
| --- | --- | --- | --- | --- |
| `local`（NLLB-200 600M） | CPU 约 10~20 条/秒 | 中上，**支持 ru→zh 直译** | 无限制 | 推荐 |
| `mymemory` | 约 5 条/秒 | 中上 | 5 千~5 万字符/天 | 全量需分 20+ 天 |
| `echo` | 极快 | 无 | — | 仅用于测试流程 |

> 为什么不直接用 Google 翻译：本机网络下 `translate.googleapis.com` 不可达，且官方 API 需付费密钥。

## 准备本地模型

```bash
mkdir -p /tmp/nllb && cd /tmp/nllb
BASE=https://hf-mirror.com/facebook/nllb-200-distilled-600M/resolve/main
for f in config.json sentencepiece.bpe.model tokenizer.json tokenizer_config.json \
         special_tokens_map.json generation_config.json pytorch_model.bin; do
  curl -L -O "$BASE/$f"
done

# Python 依赖（离线安装到 /tmp/pylibs）
python3 -m pip install --target /tmp/pylibs "transformers<4.40" torch ctranslate2 sentencepiece
```

工具会自动设置 `TRANSFORMERS_CACHE=/tmp/hf-cache`，避免写 `~/.cache` 权限问题。

## 质量保障措施

1. **只翻译文档字段**：`description` / `summary` / `x-displayName`。字段名、枚举值、`example` 里的示例数据绝不翻译（否则生成的代码和真实请求对不上）。
2. **结构化片段保护**：HTML 标签、`` `code` ``、URL、`{变量}` 翻译前替换成占位符 `⟦0⟧`，翻译后还原。支持嵌套占位符。
3. **术语修正**：`Glossary.postFix()` 把模型常见错译统一成定译，例如「装运单」→「发货单」、「销售员」→「卖家」、「类别」→「类目」。
4. **缓存与续传**：译文存 JSON，中断后重新跑只翻未完成部分。
5. **增量**：swagger 更新后，只有新增描述的文本会发去翻译。

## 已知局限

- 机器翻译质量有限，**建议抽样人工校对**（尤其是错误码说明、金额单位等关键描述）
- NLLB 对长段落可能截断，工具按 2500 字符分批降低风险
- 中文版 swagger 与原文 serparately 维护，Ozon 更新后需要重跑

## 实测结果

| 项 | 结果 |
| --- | --- |
| 唯一描述 | 4512 条 / 115 万字符 |
| 已翻译 | **4494 条（99.9%）** |
| 跳过 | 3 条超长首页文档（7.7 万、8.7 千、6.9 千字符） |
| 耗时 | 约 4 小时（本地 CPU，含中断重跑） |
| 布尔字段描述 | 216 条 100% 用模板翻译，格式统一 |

### 质量分层

| 类别 | 质量 | 示例 |
| --- | --- | --- |
| 短错误信息 | 好 | `Неверный параметр` → 参数错误 |
| 布尔字段描述 | 好（模板） | `` `true`, если есть ошибка`` → 如果有错误，则为 `true` |
| 字段说明 | 中 | `Идентификатор склада` → 仓库标识符 |
| 长段落 | 中 | 可读，偶有漏译 |

> 布尔字段描述用固定模板（`如果{}，则为 \`true\``）而非神经网络，
> 因为 NLLB 会把这类短句翻成口语（如"如果可以入，那么我们可以入"）。

## 性能提示

工具用**常驻 Python 进程**（`--server` 模式 + JSONL 逐行收发）：

- 模型只加载一次（2.4 GB，加载约 10 秒）
- 每批结束立即落盘，任意中断都可续
- `--batch-chars` 控制批次大小（默认 8 万字符），越小落盘越频繁

## 文件

```
ozon4j-generator/src/main/java/com/syt/ozon4j/generator/translate/
├── TranslateMain.java     入口（扫描/翻译/写回/缓存）
├── SwaggerTranslator.java 扫描、去重、分批、写回
├── TextProtector.java     HTML/代码/URL 占位保护
└── Glossary.java          Ozon 术语表 + 错译修正
tools/translate/translate.py  Python 翻译引擎（local / mymemory / echo）
ozon4j-generator/src/main/resources/translations/zh-CN.json  译文缓存
ozon4j-generator/src/main/resources/swagger.zh-CN.json       中文版（生成后）
```
