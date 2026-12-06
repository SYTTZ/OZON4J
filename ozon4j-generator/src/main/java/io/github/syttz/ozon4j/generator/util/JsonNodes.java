package io.github.syttz.ozon4j.generator.util;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * 遍历 Jackson 树的小工具。
 *
 * <p>OpenAPI 文档里对象是 JSON object（{@link JsonNode#isObject()}），
 * 但个别地方的类型可能是被写坏的字符串（例如 {@code "properties": {"$ref": "..."}} 之类），
 * 这里统一做防御。</p>
 */
public final class JsonNodes {

    private JsonNodes() {
    }

    /** 读取字符串字段，不存在或不是字符串返回 null。 */
    public static String str(JsonNode parent, String field) {
        if (parent == null || !parent.isObject()) {
            return null;
        }
        JsonNode node = parent.get(field);
        if (node == null || node.isNull()) {
            return null;
        }
        if (node.isValueNode()) {
            return node.asText();
        }
        return null;
    }

    /** 读取对象字段，不存在或不是对象返回 null。 */
    public static JsonNode obj(JsonNode parent, String field) {
        if (parent == null || !parent.isObject()) {
            return null;
        }
        JsonNode node = parent.get(field);
        return node != null && node.isObject() ? node : null;
    }

    /** 读取数组字段，不存在或不是数组返回空列表。 */
    public static List<JsonNode> arr(JsonNode parent, String field) {
        List<JsonNode> result = new ArrayList<>();
        if (parent == null || !parent.isObject()) {
            return result;
        }
        JsonNode node = parent.get(field);
        if (node != null && node.isArray()) {
            node.forEach(result::add);
        }
        return result;
    }

    /** 读取字符串数组，非字符串元素转成文本。 */
    public static List<String> strArr(JsonNode parent, String field) {
        List<String> result = new ArrayList<>();
        for (JsonNode node : arr(parent, field)) {
            if (node.isValueNode() && !node.isNull()) {
                result.add(node.asText());
            }
        }
        return result;
    }

    /** 遍历对象字段，顺序与文档一致。 */
    public static Iterable<Map.Entry<String, JsonNode>> fields(JsonNode node) {
        if (node == null || !node.isObject()) {
            return List.of();
        }
        List<Map.Entry<String, JsonNode>> list = new ArrayList<>();
        Iterator<Map.Entry<String, JsonNode>> it = node.fields();
        while (it.hasNext()) {
            list.add(it.next());
        }
        return list;
    }

    /** 是否存在指定字段（无论值是否为 null）。 */
    public static boolean has(JsonNode parent, String field) {
        return parent != null && parent.isObject() && parent.has(field);
    }
}
