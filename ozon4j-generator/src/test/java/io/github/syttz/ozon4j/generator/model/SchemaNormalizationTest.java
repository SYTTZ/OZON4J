package io.github.syttz.ozon4j.generator.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * schema 归一化测试：覆盖 swagger.json 里出现过的各种不规范写法。
 */
class SchemaNormalizationTest {

    private final ObjectMapper mapper = new ObjectMapper();

    private RawSchema read(String json) throws Exception {
        return SchemaReader.read(mapper.readTree(json), "#/test", null);
    }

    private String typeOf(String json) throws Exception {
        RawSchema schema = read(json);
        TypeRegistry registry = TypeRegistry.plan(new SpecDocument());
        return new TypeMapper(registry).typeOf(schema, "io.github.syttz.ozon4j.model.x").simpleName();
    }

    @Test
    void integerFormats() throws Exception {
        assertEquals("Long", typeOf("{\"type\":\"integer\",\"format\":\"int64\"}"));
        assertEquals("Integer", typeOf("{\"type\":\"integer\",\"format\":\"int32\"}"));
        assertEquals("Long", typeOf("{\"type\":\"integer\",\"format\":\"uint64\"}"));
        assertEquals("Long", typeOf("{\"type\":\"integer\"}"));
        assertEquals("Integer", typeOf("{\"type\":\"int\",\"format\":\"int32\"}"));
    }

    @Test
    void stringFormats() throws Exception {
        assertEquals("OffsetDateTime", typeOf("{\"type\":\"string\",\"format\":\"date-time\"}"));
        assertEquals("byte[]", typeOf("{\"type\":\"string\",\"format\":\"byte\"}"));
        // 文档把数字写成了字符串格式
        assertEquals("Long", typeOf("{\"type\":\"string\",\"format\":\"int64\"}"));
        // 格式里带前导空格（文档写了 "format": " YYYY-MM-DD"），trim 后识别为日期
        assertEquals("LocalDate", typeOf("{\"type\":\"string\",\"format\":\" YYYY-MM-DD\"}"));
    }

    @Test
    void numberFormats() throws Exception {
        assertEquals("Double", typeOf("{\"type\":\"number\",\"format\":\"double\"}"));
        assertEquals("Double", typeOf("{\"type\":\"number\",\"format\":\"float\"}"));
    }

    @Test
    void malformedTypesAreNormalized() throws Exception {
        assertEquals("List<String>", typeOf("{\"type\":\"array of strings\",\"items\":{\"type\":\"string\"}}"));
        assertEquals("String", typeOf("{\"type\":\"timestamp\"}"));
        assertEquals("Boolean", typeOf("{\"type\":\"bool\"}"));
        assertEquals("String", typeOf("{\"type\":\"enum\"}"));
        assertEquals("Long", typeOf("{\"type\":\"int\",\"format\":\"int64\"}"));
        assertEquals("Map<String, Object>", typeOf("{\"type\":\"object\"}"));
        assertEquals("Object", typeOf("{}"));
    }

    @Test
    void misspelledTypeKeyIsRead() throws Exception {
        // swagger.json 里有 1 处写成 "ype": "object"
        assertTrue(read("{\"ype\":\"object\"}").hasObjectShape());
    }

    @Test
    void arrayWithoutItemsDoesNotCrash() throws Exception {
        assertTrue(typeOf("{\"type\":\"array\"}").startsWith("List<"));
    }

    @Test
    void refWinsOverSiblingProperties() throws Exception {
        RawSchema schema = read("{\"$ref\":\"#/components/schemas/Foo\",\"properties\":{\"a\":{\"type\":\"string\"}}}");
        assertTrue(schema.isRef());
        assertFalse(schema.hasObjectShape());
        assertEquals("Foo", schema.refName());
    }

    @Test
    void requiredFieldsMissingFromPropertiesAreKeptButIgnoredWhenRendering() throws Exception {
        RawSchema schema = read("{\"type\":\"object\",\"required\":[\"a\",\"b\"],\"properties\":{\"a\":{\"type\":\"string\"}}}");
        assertEquals(2, schema.required.size());
        assertEquals(1, schema.properties.size());
    }

    @Test
    void enumNullIsNotTreatedAsEnum() throws Exception {
        // 文档里有 "enum": null（reportLanguage 等），此时应按普通 string 处理
        RawSchema schema = read("{\"type\":\"string\",\"enum\":null}");
        assertFalse(schema.isEnum());
        assertTrue(schema.enumValues.isEmpty());
    }

    @Test
    void enumValuesKeepOriginalText() throws Exception {
        RawSchema schema = read("{\"type\":\"string\",\"enum\":[\"A\",\"B\"]}");
        assertEquals(2, schema.enumValues.size());
        assertEquals("A", schema.enumValues.get(0).text);
    }

    @Test
    void oneOfRequiredGroupsAreCaptured() throws Exception {
        RawSchema schema = read("""
                {"type":"object","oneOf":[{"required":["offer_id"]},{"required":["product_id"]}],
                 "properties":{"offer_id":{"type":"string"},"product_id":{"type":"integer","format":"int64"}}}
                """);
        assertEquals(2, schema.oneOfRequired.size());
        assertEquals(java.util.List.of("offer_id"), schema.oneOfRequired.get(0));
    }

    @Test
    void deeplyNestedInlineObjectsAreLimitedButParsed() throws Exception {
        String json = "{\"type\":\"object\",\"properties\":{\"a\":{\"type\":\"object\",\"properties\":{\"b\":{\"type\":\"array\",\"items\":{\"type\":\"object\"}}}}}}";
        RawSchema schema = read(json);
        RawSchema inner = schema.properties.get("a").properties.get("b").itemsOrEmpty();
        assertTrue(inner.hasObjectShape());
    }
}
