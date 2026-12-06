package io.github.syttz.ozon4j.generator.translate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 把 swagger.json 里的俄文描述翻译成中文，生成中文版 swagger。
 *
 * <p>流程：</p>
 * <ol>
 *   <li>扫描 {@code description} / {@code summary} / {@code x-displayName} 中的俄文文本并去重；</li>
 *   <li>查本地缓存 {@code translations/zh-CN.json}，已翻译的跳过（断点续传）；</li>
 *   <li>剩下的交给翻译引擎（本地 NLLB 或 MyMemory）；</li>
 *   <li>结果写回缓存，并生成中文版 {@code swagger.zh-CN.json}。</li>
 * </ol>
 *
 * <pre>
 * 用法：
 *   # 1. 统计待翻译量（不翻译）
 *   java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain --scan
 *
 *   # 2. 翻译（默认本地 NLLB 模型）
 *   java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain \
 *        --engine local --model /tmp/nllb
 *
 *   # 3. 使用中文版 swagger 重新生成代码
 *   java -cp ... io.github.syttz.ozon4j.generator.GeneratorMain \
 *        --input swagger.zh-CN.json --output ozon4j-model/src/main/java
 * </pre>
 */
public final class TranslateMain {

    private static final Path DEFAULT_INPUT = Path.of("ozon4j-generator/src/main/resources/swagger.json");
    private static final Path DEFAULT_CACHE = Path.of("ozon4j-generator/src/main/resources/translations/zh-CN.json");
    private static final Path DEFAULT_OUTPUT = Path.of("ozon4j-generator/src/main/resources/swagger.zh-CN.json");
    private static final Path DEFAULT_SCRIPT = Path.of("tools/translate/translate.py");

    public static void main(String[] args) throws Exception {
        Map<String, String> opts = parseArgs(args);
        if (opts.containsKey("help")) {
            System.out.println(usage());
            return;
        }

        Path input = Path.of(opts.getOrDefault("input", DEFAULT_INPUT.toString()));
        Path cache = Path.of(opts.getOrDefault("cache", DEFAULT_CACHE.toString()));
        Path output = Path.of(opts.getOrDefault("output", DEFAULT_OUTPUT.toString()));
        Path script = Path.of(opts.getOrDefault("script", DEFAULT_SCRIPT.toString()));
        String engine = opts.getOrDefault("engine", "echo");
        int limit = Integer.parseInt(opts.getOrDefault("limit", "0"));

        SwaggerTranslator translator = new SwaggerTranslator();
        SwaggerTranslator.ScanResult scan = translator.scan(input);
        Map<String, String> translations = translator.loadTranslations(cache);
        List<String> pending = new ArrayList<>(SwaggerTranslator.pending(scan, translations));

        System.out.printf("扫描完成：%d 条唯一描述（共出现 %d 次）%n",
                scan.texts().size(), scan.totalOccurrences());
        System.out.printf("已缓存译文：%d 条，待翻译：%d 条，合计字符：%d%n",
                translations.size(), pending.size(),
                pending.stream().mapToInt(String::length).sum());

        if (opts.containsKey("scan")) {
            System.out.println("\n待翻译最多的前 10 条：");
            pending.stream().limit(10).forEach(t -> System.out.printf("  [%d 字] %s%n",
                    t.length(), t.length() > 80 ? t.substring(0, 80).replace('\n', ' ') + "..." : t.replace('\n', ' ')));
            return;
        }

        if (pending.isEmpty()) {
            System.out.println("没有待翻译文本，直接生成中文版 swagger。");
        } else {
            if (limit > 0 && pending.size() > limit) {
                pending = pending.subList(0, limit);
                System.out.printf("本次仅翻译前 %d 条（--limit）%n", limit);
            }
            translateInBatches(script, engine, opts, pending, translations, cache, translator);
        }

        int replaced = translator.applyTranslations(input, output, translations);
        System.out.printf("生成中文版 swagger：%s（替换 %d 处字段）%n", output, replaced);
    }

    /**
     * 分批翻译，每批成功后立即落盘缓存（断点续传）。
     *
     * <p>Python 进程常驻：模型只加载一次，之后逐批收发，几百批也不会重复加载。</p>
     */
    private static void translateInBatches(Path script, String engine, Map<String, String> opts,
                                           List<String> pending, Map<String, String> translations,
                                           Path cache, SwaggerTranslator translator) throws IOException {
        // 批次大小：太大会攒着不落盘，太小会频繁往返；8 万字符约等于 1000 条短文本
        int batchChars = Integer.parseInt(opts.getOrDefault("batch-chars", "80000"));
        List<List<String>> batches = SwaggerTranslator.batching(pending, batchChars);
        System.out.printf("共 %d 批，开始翻译...%n", batches.size());

        try (TranslationService service = new TranslationService(script, engine, opts)) {
            int done = 0;
            for (int i = 0; i < batches.size(); i++) {
                List<String> batch = batches.get(i);

                // 1) 占位保护（HTML / `code` / URL / {变量}）
                Map<String, TextProtector.Protected> protectedTexts = new LinkedHashMap<>();
                List<String> toTranslate = new ArrayList<>();
                for (String src : batch) {
                    TextProtector.Protected p = TextProtector.protect(src);
                    protectedTexts.put(src, p);
                    toTranslate.add(p.text());
                }

                // 2) 翻译
                List<String> result = service.translate(toTranslate);

                // 3) 还原 + 术语修正
                for (int k = 0; k < batch.size(); k++) {
                    String src = batch.get(k);
                    String translated = result.get(k);
                    if (translated != null && !translated.isBlank()) {
                        String restored = TextProtector.restore(translated, protectedTexts.get(src).placeholders());
                        translations.put(src, Glossary.postFix(restored));
                    }
                }

                done += batch.size();
                translator.saveTranslations(cache, translations);
                System.out.printf("[%d/%d] 已翻译 %d/%d 条（缓存共 %d 条）%n",
                        i + 1, batches.size(), done, pending.size(), translations.size());
            }
        }
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> result = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (!arg.startsWith("--")) {
                continue;
            }
            String key = arg.substring(2);
            if (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                result.put(key, args[++i]);
            } else {
                result.put(key, "true");
            }
        }
        return result;
    }

    public static String usage() {
        return """
                用法：TranslateMain [选项]

                  --scan                 只统计待翻译量，不翻译
                  --engine <name>        翻译引擎：local（NLLB 本地）| mymemory（免费 API）| echo（流程测试）
                  --model <dir>          本地模型目录（默认 /tmp/nllb）
                  --email <addr>         MyMemory 提升配额用
                  --limit <n>            本次最多翻译 n 条（用于试跑质量）
                  --batch-chars <n>      单批最大字符数（默认 400000；调小可更频繁落盘）
                  --input <path>         源 swagger（默认 ozon4j-generator/src/main/resources/swagger.json）
                  --cache <path>         译文缓存（默认 ozon4j-generator/src/main/resources/translations/zh-CN.json）
                  --output <path>        中文版输出（默认 ozon4j-generator/src/main/resources/swagger.zh-CN.json）
                  --script <path>        Python 引擎脚本（默认 tools/translate/translate.py）
                  --python <path>        Python 解释器（默认 python3）
                  --help                 显示帮助
                """;
    }
}
