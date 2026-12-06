package io.github.syttz.ozon4j.generator.translate;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 翻译工具测试：不依赖真实模型，验证扫描、占位保护、缓存与写回。
 */
class TranslateTest {

    private final ObjectMapper mapper = new ObjectMapper();

    // ------------------------------------------------------------------ 扫描

    @Test
    void scansOnlyTranslatableFields(@TempDir Path dir) throws Exception {
        Path swagger = dir.resolve("swagger.json");
        Files.writeString(swagger, """
                {
                  "info": {"description": "Описание", "title": "Title"},
                  "paths": {"/v1/x": {"post": {"summary": "Кратко",
                    "responses": {"200": {"description": "Успех"}}}}},
                  "components": {"schemas": {"Foo": {"description": "Объект",
                    "properties": {"name": {"description": "Имя", "enum": ["Имя"]}}}}}
                }
                """);
        SwaggerTranslator translator = new SwaggerTranslator();
        SwaggerTranslator.ScanResult scan = translator.scan(swagger);

        // 所有 description/summary 字段都被收集（含响应描述）
        assertTrue(scan.texts().containsKey("Описание"));
        assertTrue(scan.texts().containsKey("Кратко"));
        assertTrue(scan.texts().containsKey("Успех"));
        assertTrue(scan.texts().containsKey("Объект"));
        assertTrue(scan.texts().containsKey("Имя"));
        assertEquals(5, scan.texts().size(), scan.texts().keySet().toString());
        // 英文 title 不含西里尔字母，不收集
        assertFalse(scan.texts().containsKey("Title"));
    }

    @Test
    void deduplicatesAndSortsByFrequency(@TempDir Path dir) throws Exception {
        Path swagger = dir.resolve("swagger.json");
        Files.writeString(swagger, """
                {"components": {"schemas": {
                  "A": {"description": "Общее"},
                  "B": {"description": "Общее"},
                  "C": {"description": "Редкое"}
                }}}
                """);
        SwaggerTranslator translator = new SwaggerTranslator();
        SwaggerTranslator.ScanResult scan = translator.scan(swagger);
        assertEquals(2, scan.texts().size());
        assertEquals(3, scan.totalOccurrences());
        // "Общее" 出现 2 次，排前面
        assertEquals("Общее", scan.texts().keySet().iterator().next());
    }

    // ------------------------------------------------------------------ 写回

    @Test
    void appliesTranslationsAndKeepsOtherFields(@TempDir Path dir) throws Exception {
        Path input = dir.resolve("in.json");
        Files.writeString(input, """
                {"components": {"schemas": {"Foo": {
                  "description": "Объект",
                  "properties": {"name": {"description": "Имя", "type": "string",
                                          "example": "Иван"}}
                }}}}
                """);
        Map<String, String> translations = new LinkedHashMap<>();
        translations.put("Объект", "对象");
        translations.put("Имя", "名称");

        Path output = dir.resolve("out.json");
        int replaced = new SwaggerTranslator().applyTranslations(input, output, translations);
        assertEquals(2, replaced);

        var root = mapper.readTree(output.toFile());
        var foo = root.at("/components/schemas/Foo");
        assertEquals("对象", foo.get("description").asText());
        assertEquals("名称", foo.at("/properties/name/description").asText());
        // 示例值、类型等未被改动
        assertEquals("Иван", foo.at("/properties/name/example").asText());
        assertEquals("string", foo.at("/properties/name/type").asText());
    }

    @Test
    void untranslatedTextIsKeptAsIs(@TempDir Path dir) throws Exception {
        Path input = dir.resolve("in.json");
        Files.writeString(input, "{\"info\": {\"description\": \"Нет перевода\"}}");
        Path output = dir.resolve("out.json");
        int replaced = new SwaggerTranslator().applyTranslations(input, output, Map.of());
        assertEquals(0, replaced);
        assertEquals("Нет перевода",
                mapper.readTree(output.toFile()).at("/info/description").asText());
    }

    // ------------------------------------------------------------------ 缓存

    @Test
    void cacheRoundTripsAndEnablesResume(@TempDir Path dir) throws Exception {
        Path cache = dir.resolve("zh-CN.json");
        SwaggerTranslator translator = new SwaggerTranslator();
        assertTrue(translator.loadTranslations(cache).isEmpty());

        Map<String, String> translations = new LinkedHashMap<>();
        translations.put("Объект", "对象");
        translations.put("Имя", "名称");
        translator.saveTranslations(cache, translations);

        Map<String, String> loaded = translator.loadTranslations(cache);
        assertEquals(translations, loaded);
    }

    @Test
    void pendingExcludesCachedTexts() {
        Map<String, Integer> texts = new java.util.LinkedHashMap<>();
        texts.put("A", 1);
        texts.put("Б", 1);
        texts.put("В", 1);
        SwaggerTranslator.ScanResult scan = new SwaggerTranslator.ScanResult(texts, 3);
        var pending = SwaggerTranslator.pending(scan, Map.of("A", "a"));
        // Map.of 是无序的，这里按集合比较
        assertEquals(java.util.Set.of("Б", "В"), new java.util.LinkedHashSet<>(pending));
    }

    // ------------------------------------------------------------------ 分批

    @Test
    void batchingRespectsCharLimit() {
        List<List<String>> batches = SwaggerTranslator.batching(
                List.of("12345", "12345", "12345", "1"), 12);
        // 10+5 > 12 会断开，10+1 <= 12 合并
        assertEquals(2, batches.size(), batches.toString());
        assertEquals(List.of("12345", "12345"), batches.get(0));
        assertEquals(List.of("12345", "1"), batches.get(1));
        for (List<String> batch : batches) {
            assertTrue(batch.stream().mapToInt(String::length).sum() <= 12,
                    "单批超限: " + batch);
        }
    }

    @Test
    void batchingPutsOversizedTextAlone() {
        List<List<String>> batches = SwaggerTranslator.batching(List.of("x", "一二三四五六七八九十"), 5);
        assertEquals(2, batches.size(), batches.toString());
        assertEquals(List.of("一二三四五六七八九十"), batches.get(1));
    }

    // ------------------------------------------------------------------ 占位保护

    @Test
    void protectsHtmlCodeAndUrls() {
        String text = "<aside class=\"warning\">Передайте `offer_id` по ссылке https://ozon.ru/x</aside>";
        TextProtector.Protected p = TextProtector.protect(text);
        assertFalse(p.text().contains("<aside"), p.text());
        assertFalse(p.text().contains("offer_id"), p.text());
        assertFalse(p.text().contains("https://"), p.text());
        // 占位符格式为 ZZX<数字>XZZ（模型比纯符号更不容易丢弃）
        assertTrue(p.text().contains("ZZX"), p.text());

        String restored = TextProtector.restore(p.text(), p.placeholders());
        assertEquals(text, restored);
    }

    @Test
    void restoreKeepsOriginalWhenPlaceholderSurvives() {
        TextProtector.Protected p = TextProtector.protect("Используйте `sku`");
        String fakeTranslation = "使用 " + p.placeholders().keySet().iterator().next();
        assertEquals("使用 `sku`", TextProtector.restore(fakeTranslation, p.placeholders()));
    }

    @Test
    void detectsProtectedContent() {
        assertTrue(TextProtector.hasProtectedContent("<b>x</b>"));
        assertTrue(TextProtector.hasProtectedContent("`code`"));
        assertFalse(TextProtector.hasProtectedContent("простой текст"));
    }

    // ------------------------------------------------------------------ 术语表

    @Test
    void glossaryFixMapsWrongTerms() {
        assertEquals("发货单", Glossary.postFix("装运单"));
        assertEquals("发货单已创建", Glossary.postFix("装运单已创建"));
        assertEquals("原文不变", Glossary.postFix("原文不变"));
        assertTrue(Glossary.size() > 50);
    }
}
