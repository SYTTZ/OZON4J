package io.github.syttz.ozon4j.generator.render;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Javadoc 渲染测试：俄文描述里夹着 HTML 和 markdown，必须转义后才是合法注释。
 */
class JavadocsTest {

    @Test
    void htmlIsEscaped() {
        String out = Javadocs.oneLine("<aside class=\"warning\">注意</aside> & <br>");
        assertFalse(out.contains("<aside"), out);
        assertTrue(out.contains("&lt;aside"), out);
        assertTrue(out.contains("&amp;"), out);
        assertTrue(out.contains("&lt;br&gt;"), out);
    }

    @Test
    void markdownBecomesJavadocTags() {
        String out = Javadocs.oneLine("Передайте `offer_id`, либо **product_id**.");
        assertTrue(out.contains("{@code offer_id}"), out);
        assertTrue(out.contains("<b>product_id</b>"), out);
    }

    @Test
    void blankLinesCollapse() {
        String out = Javadocs.oneLine("a\n\n\n\nb");
        assertEquals("a\n\nb", out);
    }

    @Test
    void summarizeDropsTrailingColonOfListHeader() {
        String text = "Тип значения:\n- `UNKNOWN` — не определён;\n- `INDEX` — индекс.\n";
        assertEquals("Тип значения", Javadocs.summarize(text));
    }

    @Test
    void summarizeFallsBackWhenFirstLineIsOnlyHtml() {
        String text = "<br>\nОперация сравнения:\n  - `EQ` — равно,\n";
        String summary = Javadocs.summarize(text);
        assertFalse(summary.startsWith("&lt;br"), summary);
        assertTrue(summary.contains("Операция сравнения"), summary);
    }

    @Test
    void summarizeIsNullForEmptyText() {
        assertEquals(null, Javadocs.summarize(null));
        assertEquals(null, Javadocs.summarize("   "));
    }

    @Test
    void enumConstantNamesAreStableAndLegal() {
        var schema = new io.github.syttz.ozon4j.generator.model.RawSchema("#/x", null);
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        try {
            var node = mapper.readTree("{\"type\":\"string\",\"enum\":[\"OK\",\"-\",\"2\",\"value\"]}");
            var parsed = io.github.syttz.ozon4j.generator.model.SchemaReader.read(node, "#/x", null);
            var names = Javadocs.enumConstantNames(parsed, Javadocs.enumReservedNames());
            assertEquals("OK", names.get(0));
            assertEquals("EMPTY", names.get(1));
            assertEquals("N2", names.get(2));
            // "value" 与枚举自己的字段名冲突，自动加后缀
            assertEquals("value2", names.get(3));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        assertTrue(schema.enumValues.isEmpty());
    }

    // ------------------------------------------------------------------ 时间字段的使用提示

    @Test
    void dateTimeFieldExplainsUtcFormatAndConstruction() {
        RawSchema schema = new RawSchema("/x", null);
        schema.type = "string";
        schema.format = "date-time";

        List<String> hints = Javadocs.dateTimeHint(schema);
        assertEquals(3, hints.size(), hints.toString());
        assertTrue(hints.get(0).contains("Z"), hints.get(0));
        assertTrue(hints.get(0).contains("2026-01-15T10:00:00Z"), hints.get(0));
        assertTrue(hints.get(1).contains("OffsetDateTime.parse"), hints.get(1));
        assertTrue(hints.get(2).contains("withOffsetSameInstant"), hints.get(2));
    }

    @Test
    void dateFieldExplainsPattern() {
        RawSchema schema = new RawSchema("/x", null);
        schema.type = "string";
        schema.format = "date";

        List<String> hints = Javadocs.dateTimeHint(schema);
        assertEquals(2, hints.size(), hints.toString());
        assertTrue(hints.get(0).contains("yyyy-MM-dd"), hints.get(0));
        assertTrue(hints.get(1).contains("LocalDate.parse"), hints.get(1));
    }

    @Test
    void nonTimeFieldHasNoHint() {
        RawSchema text = new RawSchema("/x", null);
        text.type = "string";
        assertTrue(Javadocs.dateTimeHint(text).isEmpty());

        RawSchema integer = new RawSchema("/y", null);
        integer.type = "integer";
        integer.format = "int64";
        assertTrue(Javadocs.dateTimeHint(integer).isEmpty());
    }

    @Test
    void dateTimeHintAppearsInFieldExtras() {
        RawSchema schema = new RawSchema("/x", null);
        schema.type = "string";
        schema.format = "date-time";
        List<String> extras = Javadocs.fieldExtras(schema, false, null);
        assertTrue(extras.stream().anyMatch(e -> e.contains("ISO 8601 UTC")), extras.toString());
    }
}
