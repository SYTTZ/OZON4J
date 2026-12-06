package io.github.syttz.ozon4j.generator.render;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * 渲染 enum。
 *
 * <p>Ozon 的枚举值都是字符串，但文档里偶尔会出现数字枚举（{@code "type": "integer", "enum": [...]}），
 * 所以统一用"字符串 value + {@code @JsonValue}/{@code @JsonCreator}"的写法，兼容性最好。</p>
 *
 * <pre>
 * public enum RatingStatusEnum {
 *     UNKNOWN("UNKNOWN"),
 *     OK("OK");
 *
 *     &#64;JsonValue
 *     private final String value;
 *
 *     RatingStatusEnum(String value) { this.value = value; }
 *
 *     &#64;JsonCreator
 *     public static RatingStatusEnum fromValue(String value) { ... }
 * }
 * </pre>
 */
public final class EnumRenderer {

    /** 当 enum 值为数字时（本 swagger 没有，但别的文档可能有），value 类型跟着变。 */
    private static boolean isNumericEnum(RawSchema schema) {
        if (schema.enumValues.isEmpty()) {
            return false;
        }
        for (RawSchema.EnumValue value : schema.enumValues) {
            if (value.node == null || !value.node.isNumber()) {
                return false;
            }
        }
        return true;
    }

    public String render(TypeRegistry.TypeInfo info) {
        RawSchema schema = info.schema;
        boolean numeric = isNumericEnum(schema);
        String valueType = numeric ? "Long" : "String";

        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", summary(schema), null);
        sb.append("public enum ").append(info.className).append(" {\n\n");

        List<String> names = Javadocs.enumConstantNames(schema, Javadocs.enumReservedNames());
        for (int i = 0; i < schema.enumValues.size(); i++) {
            RawSchema.EnumValue value = schema.enumValues.get(i);
            boolean last = i == schema.enumValues.size() - 1;
            if (numeric) {
                sb.append("    ").append(names.get(i)).append('(').append(numericLiteral(value.text)).append(')').append(last ? ";\n" : ",\n");
            } else {
                // 常量的 Java 名（例如 EMPTY）与 JSON 值（例如 "-"）分开声明，非法的 JSON 值也能精确往返
                sb.append("    ").append(names.get(i)).append('(').append('"').append(Escape.javaString(value.text)).append('"').append(')')
                        .append(last ? ";\n" : ",\n");
            }
        }

        sb.append('\n');
        if (numeric) {
            sb.append("    @JsonValue\n");
            sb.append("    private final Long value;\n\n");
        } else {
            sb.append("    /** 文档中声明的原始取值，序列化时会原样写出。 */\n");
            sb.append("    @JsonValue\n");
            sb.append("    private final String value;\n\n");
        }
        sb.append("    ").append(info.className).append('(').append(valueType).append(" value) {\n");
        sb.append("        this.value = value;\n");
        sb.append("    }\n\n");
        sb.append("    public ").append(valueType).append(" getValue() {\n");
        sb.append("        return value;\n");
        sb.append("    }\n\n");
        sb.append("    @JsonCreator\n");
        sb.append("    public static ").append(info.className).append(" fromValue(").append(valueType).append(" value) {\n");
        sb.append("        for (").append(info.className).append(" candidate : values()) {\n");
        sb.append("            if (candidate.value.equals(value)) {\n");
        sb.append("                return candidate;\n");
        sb.append("            }\n");
        sb.append("        }\n");
        sb.append("        return null;\n");
        sb.append("    }\n");
        sb.append("}\n");
        Set<String> imports = new TreeSet<>(Set.of(
                "com.fasterxml.jackson.annotation.JsonCreator",
                "com.fasterxml.jackson.annotation.JsonValue"));
        return PojoRenderer.renderFile(info.packageName, imports, sb.toString());
    }

    /** 类注释只取描述的第一行（"标题：列表"写法会丢掉末尾冒号），完整内容太啰嗦。 */
    private static String summary(RawSchema schema) {
        return Javadocs.summarize(schema.description);
    }

    static String numericLiteral(String text) {
        try {
            return Long.parseLong(text.strip()) + "L";
        } catch (NumberFormatException e) {
            // 超长/小数数字：保留原样（Long.parseLong 失败说明不是整数枚举，按字符串处理更安全）
            return "0L";
        }
    }
}
