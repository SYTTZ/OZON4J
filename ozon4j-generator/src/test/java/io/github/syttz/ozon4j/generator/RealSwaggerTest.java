package io.github.syttz.ozon4j.generator;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * 对真实 swagger.json 的生成结果做结构校验。
 */
class RealSwaggerTest {

    @Test
    void everySchemaBecomesAFileWithPackage() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();

        assertTrue(outputs.size() > 2300, "文件数异常：" + outputs.size());
        for (var entry : outputs.entrySet()) {
            String source = entry.getValue();
            assertTrue(source.startsWith("package io.github.syttz.ozon4j.model."), "缺少 package：" + entry.getKey());
        }
    }

    @Test
    void classNamesAreGloballyUniqueIgnoringCase() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var names = TestFixtures.generatedSources().keySet().stream()
                .map(p -> p.getFileName().toString().toLowerCase(java.util.Locale.ROOT)).toList();
        // macOS / Windows 文件系统不区分大小写，只差大小写的类名会互相覆盖
        assertEquals(names.size(), names.stream().distinct().count(), "存在同名类，导入或落盘会冲突");
    }

    @Test
    void enumsImportTheirAnnotations() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();
        int enums = 0;
        for (var entry : outputs.entrySet()) {
            String source = entry.getValue();
            if (!source.contains("public enum ")) {
                continue;
            }
            enums++;
            assertTrue(source.contains("import com.fasterxml.jackson.annotation.JsonValue;"), entry.getKey().toString());
            assertTrue(source.contains("import com.fasterxml.jackson.annotation.JsonCreator;"), entry.getKey().toString());
        }
        assertTrue(enums > 300, "枚举数量异常：" + enums);
    }

    @Test
    void emptyObjectsDoNotDeclareAllArgsConstructor() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();
        String empty = TestFixtures.sourceOf(outputs, "V1Empty");
        // 空类同时加 @NoArgsConstructor 与 @AllArgsConstructor 会产生两个无参构造器
        assertFalse(empty.contains("@AllArgsConstructor"), empty);
        assertTrue(empty.contains("@NoArgsConstructor"), empty);
        // 有字段的类则两个都要
        String normal = TestFixtures.sourceOf(outputs, "SellerInfoResponseRating");
        assertTrue(normal.contains("@AllArgsConstructor"), normal);
    }

    @Test
    void illegalPropertyNameKeepsOriginalJsonName() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();
        String source = outputs.values().stream()
                .filter(s -> s.contains("@JsonProperty(\"@type\")"))
                .findFirst().orElseThrow(() -> new AssertionError("没有找到含 @type 属性的类"));
        assertTrue(source.contains("private String atType;"), source);
    }

    @Test
    void moneyCollisionGetsDifferentClassNames() throws Exception {
        // swagger.json 里 money.Money 与 moneyMoney 是两份不同定义，去符号后同名
        String json = """
                {"components": {"schemas": {
                    "moneyMoney": {"type": "object", "properties": {"amount": {"type": "string"}}},
                    "money.Money": {"type": "object", "properties": {"amount": {"type": "string"}}}
                }}, "paths": {}}
                """;
        var doc = io.github.syttz.ozon4j.generator.model.SpecDocument.parse(new com.fasterxml.jackson.databind.ObjectMapper().readTree(json));
        var registry = io.github.syttz.ozon4j.generator.model.TypeRegistry.plan(doc);
        String a = registry.infoOfSource("moneyMoney").className;
        String b = registry.infoOfSource("money.Money").className;
        org.junit.jupiter.api.Assertions.assertNotEquals(a, b);
    }

    @Test
    void sourcesContainNoIllegalTokens() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();
        Pattern illegalField = Pattern.compile("private\\s+[\\w$.<>\\[\\],\\s]+\\s+([0-9]\\w*|@\\w*)\\s*;");
        Pattern illegalClassName = Pattern.compile("(class|enum) (class|default|int|long|void|enum)\\b");
        Pattern unescapedAmp = Pattern.compile("&(?!amp;|lt;|gt;|quot;|#)");
        // 字段声明必须形如 `private <类型> <名字>;`，名字里不能出现 '.'
        Pattern qualifiedFieldName = Pattern.compile("private [\\w.<>\\[\\]]+ (\\w+\\.\\w+);");
        for (var entry : outputs.entrySet()) {
            String source = entry.getValue();
            Matcher m = illegalField.matcher(source);
            assertFalse(m.find(), entry.getKey() + " 非法字段名：" + (m.hitEnd() ? "" : m.group(1)));
            assertFalse(illegalClassName.matcher(source).find(), entry.getKey() + " 非法类名");
            assertFalse(unescapedAmp.matcher(source).find(), entry.getKey() + " 注释中有未转义的 &");
            Matcher q = qualifiedFieldName.matcher(source);
            assertFalse(q.find(), entry.getKey() + " 字段名非法：" + (q.hitEnd() ? "" : q.group(1)));
        }
    }

    @Test
    void crossPackageReferencesUseFullyQualifiedNames() {
        assumeTrue(TestFixtures.hasSwagger(), "缺少 swagger.json，跳过");
        var outputs = TestFixtures.generatedSources();
        // 跨包引用一律写全限定名：总能在字段或 List 泛型参数位置合法出现
        for (var entry : outputs.entrySet()) {
            String source = entry.getValue();
            Matcher m = Pattern.compile("private ([\\w$.]+)(?:<([^>]+)>)? (\\w+);").matcher(source);
            while (m.find()) {
                String type = m.group(1);
                if ("List".equals(type)) {
                    type = m.group(2);
                }
                if (type == null || !Character.isUpperCase(type.charAt(0)) || JAVA_LANG.contains(type)) {
                    continue;
                }
                String typeName = type;
                boolean fqn = typeName.contains(".");
                boolean imported = Pattern.compile("import ([\\w.]+);")
                        .matcher(source).results().anyMatch(r -> r.group(1).endsWith("." + typeName));
                assertTrue(fqn || imported || isSamePackage(outputs, entry.getKey(), type),
                        entry.getKey() + " 引用了未解析的类型 " + type);
            }
        }
    }

    /** java.lang 里的常见包装类，不需要 import。 */
    private static final java.util.Set<String> JAVA_LANG = java.util.Set.of(
            "String", "Long", "Integer", "Double", "Boolean", "Object", "Float", "Short", "Byte", "Character");

    private static boolean isSamePackage(java.util.Map<java.nio.file.Path, String> outputs, java.nio.file.Path file, String type) {
        java.nio.file.Path parent = file.getParent();
        return outputs.keySet().stream()
                .anyMatch(p -> p.getFileName().toString().equals(type + ".java") && parent.equals(p.getParent()));
    }
}
