package io.github.syttz.ozon4j.generator.model;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.syttz.ozon4j.generator.util.JsonNodes;

import java.util.List;

/**
 * 把 JSON 树读成 {@link RawSchema}。所有"不规范写法"都在这里集中降级处理。
 */
public final class SchemaReader {

    /** 防止极端嵌套导致栈溢出（本 swagger 最深约 8 层）。 */
    private static final int MAX_DEPTH = 64;

    private SchemaReader() {
    }

    /**
     * @param node       schema 的 JSON 节点
     * @param pointer    位置（用于日志）
     * @param componentName components.schemas 的 key；内联传 null
     */
    public static RawSchema read(JsonNode node, String pointer, String componentName) {
        return read(node, pointer, componentName, 0);
    }

    private static RawSchema read(JsonNode node, String pointer, String componentName, int depth) {
        RawSchema s = new RawSchema(pointer, componentName);
        if (node == null || node.isNull() || depth > MAX_DEPTH) {
            return s;
        }
        // 个别 $ref 写成了字符串本身
        if (node.isTextual()) {
            s.ref = node.asText().startsWith("#/") ? node.asText() : null;
            return s;
        }
        if (!node.isObject()) {
            return s;
        }

        s.ref = JsonNodes.str(node, "$ref");
        s.type = JsonNodes.str(node, "type");
        if (s.type == null) {
            // 文档里有 1 处拼写成了 "ype": "object"
            s.type = JsonNodes.str(node, "ype");
        }
        s.format = JsonNodes.str(node, "format");
        s.title = JsonNodes.str(node, "title");
        s.description = JsonNodes.str(node, "description");
        s.nullable = bool(node, "nullable") || "true".equalsIgnoreCase(String.valueOf(JsonNodes.str(node, "nullable")));
        s.deprecated = bool(node, "deprecated");
        s.readOnly = bool(node, "readOnly");
        s.writeOnly = bool(node, "writeOnly");
        s.minLength = intVal(node, "minLength");
        s.maxLength = intVal(node, "maxLength");
        s.pattern = JsonNodes.str(node, "pattern");
        s.minimum = doubleVal(node, "minimum");
        s.maximum = doubleVal(node, "maximum");
        s.defaultValueNode = node.get("default");

        readEnum(node, s);
        readOneOf(node, s);

        JsonNode items = JsonNodes.obj(node, "items");
        if (items != null) {
            s.items = read(items, pointer + "/items", null, depth + 1);
        }

        // 注意：如果 schema 本身是 $ref，同级的 properties 是无效的（OpenAPI 规范里 $ref 只能单独存在）。
        // 本 swagger 里 896 个属性是纯 $ref，没有"$ref + properties"的怪写法；这里只在没有 $ref 时读 properties，
        // 防御性地避免造出"引用类 + 内联类"两份互相矛盾的模型
        JsonNode properties = JsonNodes.obj(node, "properties");
        if (properties != null && s.ref == null) {
            for (var entry : JsonNodes.fields(properties)) {
                JsonNode propNode = entry.getValue();
                if (propNode == null || propNode.isNull()) {
                    continue;
                }
                s.properties.put(entry.getKey(), read(propNode, pointer + "/properties/" + entry.getKey(), null, depth + 1));
            }
        }
        s.required.addAll(JsonNodes.strArr(node, "required"));
        return s;
    }

    private static void readEnum(JsonNode node, RawSchema s) {
        if (!JsonNodes.has(node, "enum")) {
            return;
        }
        s.enumDeclared = true;
        JsonNode enumNode = node.get("enum");
        if (enumNode == null || !enumNode.isArray()) {
            return;
        }
        for (JsonNode value : enumNode) {
            s.enumValues.add(new RawSchema.EnumValue(value));
        }
    }

    private static void readOneOf(JsonNode node, RawSchema s) {
        for (JsonNode branch : JsonNodes.arr(node, "oneOf")) {
            List<String> required = JsonNodes.strArr(branch, "required");
            if (!required.isEmpty()) {
                s.oneOfRequired.add(required);
            } else {
                // oneOf 分支只有 $ref 的情况：记下引用名
                String ref = JsonNodes.str(branch, "$ref");
                if (ref != null) {
                    s.oneOfRequired.add(List.of(ref.substring(ref.lastIndexOf('/') + 1)));
                }
            }
        }
    }

    private static boolean bool(JsonNode node, String field) {
        JsonNode n = node.get(field);
        return n != null && n.isBoolean() ? n.asBoolean() : "true".equalsIgnoreCase(JsonNodes.str(node, field));
    }

    private static Integer intVal(JsonNode node, String field) {
        JsonNode n = node.get(field);
        return n != null && n.isNumber() ? n.intValue() : null;
    }

    private static Double doubleVal(JsonNode node, String field) {
        JsonNode n = node.get(field);
        return n != null && n.isNumber() ? n.doubleValue() : null;
    }
}
