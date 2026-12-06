package io.github.syttz.ozon4j.generator.model;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 从 JSON 树里"宽松地"读出来的 schema 快照，只保留生成代码需要的信息。
 *
 * <p>之所以不直接用 Jackson 反序列化成 OpenAPI 官方模型：swagger.json 里有不少不规范写法
 * （{@code type: "array of strings"}、{@code format: " YYYY-MM-DD"}、{@code type: "timestamp"}、
 * {@code "ype": "object"}、{@code properties} 里直接写 {@code $ref} ……），
 * 严格模型会直接报错。这里的规则是：**永远不抛异常，拿不准的字段降级**，
 * 保底产物必须能编译。</p>
 */
public final class RawSchema {

    /** schema 在文档里的位置，用于报错定位。 */
    public final String pointer;
    /** components.schemas 的 key；内联 schema 为 null。 */
    public final String componentName;

    public String ref;
    public String type;
    public String format;
    public String title;
    public String description;
    public boolean nullable;
    public boolean deprecated;
    public boolean readOnly;
    public boolean writeOnly;

    /** 枚举取值，保留文档顺序；每个值用 {@link EnumValue} 表示。 */
    public final List<EnumValue> enumValues = new ArrayList<>();

    /** 是否有 enum 字段（即使是 null，例如 {@code "enum": null}）。 */
    public boolean enumDeclared;

    /** oneOf 分支的 required 集合，用来生成"必须至少给其中一个"的注释。 */
    public final List<List<String>> oneOfRequired = new ArrayList<>();

    public RawSchema items;
    public final Map<String, RawSchema> properties = new LinkedHashMap<>();
    public final List<String> required = new ArrayList<>();

    /** 原始 defaultValue 的 JSON 文本，渲染时再按字段类型决定是否输出。 */
    public JsonNode defaultValueNode;
    public Integer minLength;
    public Integer maxLength;
    public String pattern;
    public Double minimum;
    public Double maximum;

    public RawSchema(String pointer, String componentName) {
        this.pointer = pointer;
        this.componentName = componentName;
    }

    public boolean isRef() {
        return ref != null;
    }

    /** 取最后一个 '/' 后的名字，例如 {@code #/components/schemas/money.Money -> money.Money}。 */
    public String refName() {
        if (ref == null) {
            return null;
        }
        int idx = ref.lastIndexOf('/');
        return idx >= 0 && idx + 1 < ref.length() ? ref.substring(idx + 1) : ref;
    }

    /** 只有"声明了 enum 且有元素"才算枚举；{@code "enum": null}（文档里 reportLanguage 等 5 处）按普通类型处理。 */
    public boolean isEnum() {
        return !enumValues.isEmpty();
    }

    public boolean isArray() {
        String t = normalizedType();
        return "array".equals(t) || (t == null && items != null);
    }

    /** 是否应当生成一个 POJO 类：有 properties 即可，不要求 type 一定是 "object"（兼容文档里 type 缺失/拼错的写法）。 */
    public boolean isObject() {
        return hasObjectShape() && !isEnum();
    }

    /** 把字符串形态的类型统一成小写基础类型；无法识别返回 null。 */
    public String normalizedType() {
        if (type == null) {
            if (!properties.isEmpty()) {
                return "object";
            }
            return null;
        }
        String t = type.trim().toLowerCase();
        return switch (t) {
            case "integer", "int", "int32", "int64", "long", "uint", "uint32", "uint64", "short", "byte" -> "integer";
            case "number", "float", "double", "decimal" -> "number";
            case "string", "str", "text" -> "string";
            case "boolean", "bool" -> "boolean";
            case "array", "array of strings" -> "array";
            case "object" -> "object";
            case "timestamp" -> "string";
            default -> {
                // 未知类型：有 properties 当对象处理，否则当字符串
                yield properties.isEmpty() ? "string" : "object";
            }
        };
    }

    public boolean hasObjectShape() {
        return !properties.isEmpty() || (type != null && "object".equalsIgnoreCase(type.trim()));
    }

    /** 没有 properties 的 object（例如 {@code {"type":"object"}}）：改用 Map 而不是空 POJO。 */
    public boolean isMapLike() {
        return hasObjectShape() && properties.isEmpty();
    }

    /** 数组元素（缺省时创建 TODO 元素）。 */
    public RawSchema itemsOrEmpty() {
        if (items != null) {
            return items;
        }
        RawSchema unknown = new RawSchema(pointer + "/items?", null);
        unknown.description = "TODO 文档未声明 items 类型";
        return unknown;
    }

    /** 用于生成文档片段。 */
    public String displayName() {
        return componentName != null ? componentName : pointer;
    }

    /** 枚举值对象：保留原始 JSON 形态以便生成 {@code @JsonProperty("2")}。 */
    public static final class EnumValue {
        public final JsonNode node;
        public final String text;
        /** 是否可以用作 Java 标识符常量名。 */
        public final boolean identifierSafe;
        public final String javaName;

        public EnumValue(JsonNode node) {
            this.node = node;
            this.text = node == null || node.isNull() ? "null" : node.asText();
            this.identifierSafe = node != null && !node.isNull() && text.matches("[A-Za-z_$][A-Za-z0-9_$]*");
            this.javaName = identifierSafe ? text : Names.toConstantName(text);
        }

        public boolean matchesDefault(String defaultText) {
            return defaultText != null && defaultText.equals(text);
        }
    }
}
