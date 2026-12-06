package io.github.syttz.ozon4j.generator.render;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.model.TypeMapper;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;
import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * 渲染 POJO：
 *
 * <pre>
 * &#64;Data
 * &#64;Builder
 * &#64;NoArgsConstructor
 * &#64;AllArgsConstructor
 * &#64;JsonIgnoreProperties(ignoreUnknown = true)
 * public class SellerInfoResponseRating {
 *     &#64;JsonProperty("value_type")
 *     private SellerInfoResponseRatingTypeEnum valueType;
 * }
 * </pre>
 *
 * <p>要点：</p>
 * <ul>
 *   <li>字段名驼峰化，但**总是**输出 {@code @JsonProperty(原始名)}，不依赖 Jackson 的命名策略；</li>
 *   <li>非法字段名（本 swagger 里的 {@code @type}）自动改名，原始名保留在注解里；</li>
 *   <li>{@code byte[]} 字段加 {@code @JsonFormat(shape = STRING)}，与 base64 字符串互转；</li>
 *   <li>oneOf（"以下字段至少提供一个"）和 required 缺字段的文档 bug 都写进注释。</li>
 * </ul>
 */
public final class PojoRenderer {

    private final TypeMapper typeMapper;

    public PojoRenderer(TypeMapper typeMapper) {
        this.typeMapper = typeMapper;
    }

    public String render(TypeRegistry.TypeInfo info) {
        RawSchema schema = info.schema;
        String pkg = info.packageName;
        Set<String> imports = new TreeSet<>();
        imports.add("com.fasterxml.jackson.annotation.JsonIgnoreProperties");
        imports.add("lombok.AllArgsConstructor");
        imports.add("lombok.Builder");
        imports.add("lombok.Data");
        imports.add("lombok.NoArgsConstructor");

        StringBuilder fields = new StringBuilder();
        List<String> usedFieldNames = new ArrayList<>();
        for (var entry : schema.properties.entrySet()) {
            renderField(fields, pkg, imports, schema, entry.getKey(), entry.getValue(), usedFieldNames);
        }

        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", classSummary(schema), classExtras(schema));
        sb.append("@Data\n");
        sb.append("@Builder\n");
        sb.append("@NoArgsConstructor\n");
        // 空对象（例如 v1Empty）不能再加 @AllArgsConstructor：它会和 @NoArgsConstructor 生成同一个无参构造器
        if (!schema.properties.isEmpty()) {
            sb.append("@AllArgsConstructor\n");
        }
        sb.append("@JsonIgnoreProperties(ignoreUnknown = true)\n");
        sb.append("public class ").append(info.className).append(" {\n");
        if (fields.length() == 0) {
            fields.append("\n    // 文档中该对象没有声明任何字段（空对象）\n");
        }
        sb.append(fields);
        sb.append("}\n");
        return renderFile(pkg, imports, sb.toString());
    }

    private void renderField(StringBuilder fields, String pkg, Set<String> imports, RawSchema parent,
                             String jsonName, RawSchema schema, List<String> usedFieldNames) {
        String baseFieldName = Names.toFieldName(jsonName);
        String fieldName = baseFieldName;
        int suffix = 2;
        while (usedFieldNames.contains(fieldName)) {
            fieldName = baseFieldName + suffix++;
        }
        usedFieldNames.add(fieldName);

        TypeMapper.JavaType javaType = typeMapper.typeOf(schema, pkg);
        imports.addAll(javaType.imports());
        imports.add("com.fasterxml.jackson.annotation.JsonProperty");
        boolean required = parent.required.contains(jsonName);

        List<String> extras = new ArrayList<>();
        String oneOfHint = Javadocs.oneOfHint(schema);
        if (oneOfHint != null) {
            extras.add(oneOfHint);
        }
        extras.addAll(Javadocs.fieldExtras(schema, required, defaultValueText(schema)));

        fields.append('\n');
        // 首行只放描述摘要，列表/约束放在空白行之后，避免每个字段都刷一大段俄文
        Javadocs.append(fields, "    ", Javadocs.summarize(schema.description), extras);
        fields.append("    @JsonProperty(\"").append(Escape.json(jsonName)).append("\")\n");
        if ("byte[]".equals(javaType.simpleName())) {
            imports.add("com.fasterxml.jackson.annotation.JsonFormat");
            fields.append("    @JsonFormat(shape = JsonFormat.Shape.STRING)\n");
        }
        fields.append("    private ").append(javaType.simpleName()).append(' ').append(fieldName).append(";\n");
    }

    /** 拼装 package + import + 类体。 */
    public static String renderFile(String pkg, Set<String> imports, String body) {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(pkg).append(";\n\n");
        Set<String> sorted = new TreeSet<>(imports);
        for (String imp : sorted) {
            sb.append("import ").append(imp).append(";\n");
        }
        sb.append('\n').append(body);
        return sb.toString();
    }

    /** 类注释首行：描述摘要；没有描述时不用 schema key（俄文文档里它只是无意义的内部名）。 */
    private static String classSummary(RawSchema schema) {
        return Javadocs.summarize(schema.description);
    }

    private static List<String> classExtras(RawSchema schema) {
        List<String> extras = new ArrayList<>();
        // required 里声明了但 properties 里没有的字段：文档 bug，本 swagger 有 13 处
        for (String required : schema.required) {
            if (!schema.properties.containsKey(required)) {
                extras.add("注意：文档要求 `" + required + "` 必填，但没有给出它的定义，已忽略。");
            }
        }
        // 多行描述（"标题：列表"写法）的完整内容放在首行摘要下面的空白行之后
        if (schema.description != null && Javadocs.oneLine(schema.description).contains("\n")) {
            extras.add(schema.description);
        }
        String oneOf = Javadocs.oneOfHint(schema);
        if (oneOf != null) {
            extras.add(oneOf);
        }
        boolean objectLike = "object".equals(schema.normalizedType()) || schema.normalizedType() == null;
        if (!objectLike && !schema.properties.isEmpty()) {
            extras.add("注意：文档把该对象声明为 `" + schema.type + "`，这里按对象生成。");
        }
        if (schema.properties.isEmpty()) {
            extras.add("该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。");
        }
        return extras;
    }

    private static String defaultValueText(RawSchema schema) {
        var node = schema.defaultValueNode;
        if (node == null || node.isNull()) {
            return null;
        }
        String text = node.isTextual() ? node.asText() : node.toString();
        return text.isBlank() ? null : text;
    }
}
