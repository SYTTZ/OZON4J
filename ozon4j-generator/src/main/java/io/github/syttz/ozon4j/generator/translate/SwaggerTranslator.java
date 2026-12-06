package io.github.syttz.ozon4j.generator.translate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 扫描 swagger.json 里的俄文描述，收集待翻译文本；并可把译文写回，生成中文版 swagger。
 *
 * <p>设计要点：</p>
 * <ul>
 *   <li><b>只翻译文档性字段</b>：{@code description} / {@code summary} / {@code x-displayName}。
 *       schema 名、字段名、枚举值、{@code example} 里的示例数据一律不动，
 *       否则会破坏生成代码与真实请求的对应关系；</li>
 *   <li><b>按原文去重</b>：4017 条唯一描述 → 只请求 4017 次，而不是 9191 次；</li>
 *   <li><b>译文缓存</b>：结果存成 JSON，已翻译的不再请求，支持断点续传与增量更新；</li>
 *   <li><b>保留结构</b>：HTML 标签、Markdown、{@code `code`}、URL 在翻译前占位，
 *       翻译后还原，避免被模型破坏。</li>
 * </ul>
 */
public final class SwaggerTranslator {

    /** 需要翻译的字段名（白名单）。 */
    private static final Set<String> TRANSLATABLE_KEYS = Set.of(
            "description", "summary", "x-displayName");

    private static final Pattern CYRILLIC = Pattern.compile("[А-Яа-яЁё]");

    /**
     * 放宽 Jackson 限制：swagger 里有单条 46 万字符的长文档，翻译后作为缓存 key 会超过默认 5 万上限。
     * StreamReadConstraints 只能通过 JsonFactory 设置。
     */
    static ObjectMapper relaxedMapper() {
        com.fasterxml.jackson.core.JsonFactory factory = com.fasterxml.jackson.core.JsonFactory.builder()
                .streamReadConstraints(com.fasterxml.jackson.core.StreamReadConstraints.builder()
                        .maxStringLength(Integer.MAX_VALUE)
                        .maxNameLength(Integer.MAX_VALUE)
                        .maxNestingDepth(2000)
                        .build())
                .build();
        return new ObjectMapper(factory);
    }

    private final ObjectMapper mapper = relaxedMapper();

    // ------------------------------------------------------------------ 扫描

    /** 扫描结果：唯一原文 -> 出现次数。 */
    public record ScanResult(Map<String, Integer> texts, int totalOccurrences) {
    }

    /** 扫描待翻译文本（按出现次数从多到少排序，便于先翻高频的）。 */
    public ScanResult scan(Path swagger) throws IOException {
        JsonNode root = mapper.readTree(swagger.toFile());
        Map<String, Integer> counts = new LinkedHashMap<>();
        collect(root, counts);
        // 按出现次数降序
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(counts.entrySet());
        sorted.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        Map<String, Integer> ordered = new LinkedHashMap<>();
        int total = 0;
        for (var e : sorted) {
            ordered.put(e.getKey(), e.getValue());
            total += e.getValue();
        }
        return new ScanResult(ordered, total);
    }

    private void collect(JsonNode node, Map<String, Integer> out) {
        if (node == null) {
            return;
        }
        if (node.isObject()) {
            for (var entry : node.properties()) {
                String key = entry.getKey();
                JsonNode value = entry.getValue();
                if (TRANSLATABLE_KEYS.contains(key) && value.isTextual()
                        && CYRILLIC.matcher(value.asText()).find()) {
                    // 归一化：同一文本在文档里可能带/不带尾随换行，视为同一条，避免重复翻译
                    out.merge(value.asText().strip(), 1, Integer::sum);
                } else {
                    collect(value, out);
                }
            }
        } else if (node.isArray()) {
            for (JsonNode item : node) {
                collect(item, out);
            }
        }
    }

    // ------------------------------------------------------------------ 加载 / 保存缓存

    /** 载入已有译文（原文 -> 译文）。文件不存在时返回空表。 */
    public Map<String, String> loadTranslations(Path cacheFile) throws IOException {
        Map<String, String> result = new LinkedHashMap<>();
        if (!Files.isRegularFile(cacheFile)) {
            return result;
        }
        JsonNode root = mapper.readTree(cacheFile.toFile());
        root.properties().forEach(e -> result.put(e.getKey(), e.getValue().asText()));
        return result;
    }

    /** 保存译文缓存（保持稳定顺序，便于 diff）。 */
    public void saveTranslations(Path cacheFile, Map<String, String> translations) throws IOException {
        ObjectNode node = mapper.createObjectNode();
        for (var e : translations.entrySet()) {
            node.put(e.getKey(), e.getValue());
        }
        Files.createDirectories(cacheFile.getParent());
        Files.writeString(cacheFile, mapper.writerWithDefaultPrettyPrinter().writeValueAsString(node)
                + "\n", StandardCharsets.UTF_8);
    }

    // ------------------------------------------------------------------ 写回

    /**
     * 把译文写回 swagger，生成中文版文件。
     *
     * @return 实际替换的字段数；未翻译的原文保持原样
     */
    public int applyTranslations(Path input, Path output, Map<String, String> translations) throws IOException {
        JsonNode root = mapper.readTree(input.toFile());
        int[] replaced = {0};
        JsonNode translated = replace(root, translations, replaced);
        Files.createDirectories(output.getParent());
        Files.writeString(output, mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(translated) + "\n", StandardCharsets.UTF_8);
        return replaced[0];
    }

    private JsonNode replace(JsonNode node, Map<String, String> translations, int[] replaced) {
        if (node == null) {
            return node;
        }
        if (node.isObject()) {
            ObjectNode copy = mapper.createObjectNode();
            for (var entry : node.properties()) {
                String key = entry.getKey();
                JsonNode value = entry.getValue();
                if (TRANSLATABLE_KEYS.contains(key) && value.isTextual()) {
                    String zh = translations.get(value.asText().strip());
                    if (zh != null) {
                        copy.set(key, TextNode.valueOf(zh));
                        replaced[0]++;
                        continue;
                    }
                }
                copy.set(key, replace(value, translations, replaced));
            }
            return copy;
        }
        if (node.isArray()) {
            var array = mapper.createArrayNode();
            node.forEach(item -> array.add(replace(item, translations, replaced)));
            return array;
        }
        return node;
    }

    // ------------------------------------------------------------------ 分批

    /**
     * 把待翻译文本切成批次，每批总字符数不超过 {@code maxChars}，避免单次请求过大。
     */
    public static List<List<String>> batching(List<String> texts, int maxChars) {
        List<List<String>> batches = new ArrayList<>();
        List<String> current = new ArrayList<>();
        int size = 0;
        for (String text : texts) {
            if (!current.isEmpty() && size + text.length() > maxChars) {
                batches.add(current);
                current = new ArrayList<>();
                size = 0;
            }
            current.add(text);
            size += text.length();
        }
        if (!current.isEmpty()) {
            batches.add(current);
        }
        return batches;
    }

    /** 尚未翻译的原文（保持顺序）。 */
    public static Set<String> pending(ScanResult scan, Map<String, String> translations) {
        Set<String> result = new LinkedHashSet<>();
        for (String text : scan.texts().keySet()) {
            if (!translations.containsKey(text)) {
                result.add(text);
            }
        }
        return result;
    }
}
