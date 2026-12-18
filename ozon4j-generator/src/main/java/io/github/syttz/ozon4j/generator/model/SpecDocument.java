package io.github.syttz.ozon4j.generator.model;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.syttz.ozon4j.generator.util.JsonNodes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 整个 OpenAPI 文档解析后的结果。
 */
public final class SpecDocument {

    public String title;
    public String version;

    /** components.schemas，保留文档顺序。 */
    public final Map<String, RawSchema> schemas = new LinkedHashMap<>();

    /** components.parameters 的名字（请求头等）。 */
    public final Map<String, List<String>> parameterNames = new LinkedHashMap<>();

    /** components.requestBodies 的原始 JSON，$ref 解析用。 */
    public final Map<String, JsonNode> componentRequestBodies = new LinkedHashMap<>();

    /** paths，保留文档顺序。 */
    public final List<ApiOperation> operations = new ArrayList<>();

    /** paths 里出现过的 tag，按首次出现顺序。 */
    public final Set<String> usedTags = new LinkedHashSet<>();

    /** tag -> 简短显示名（顶层 tags 的 x-displayName），用于文档里的中文说明。 */
    public final Map<String, String> tagDisplayNames = new LinkedHashMap<>();

    public static SpecDocument parse(JsonNode root) {
        SpecDocument doc = new SpecDocument();
        JsonNode info = JsonNodes.obj(root, "info");
        doc.title = JsonNodes.str(info, "title");
        doc.version = JsonNodes.str(info, "version");

        // 顶层 tags：x-displayName 是简短中文名（如 "商品的条码"），文档列表用它
        for (JsonNode tag : JsonNodes.arr(root, "tags")) {
            String name = JsonNodes.str(tag, "name");
            if (name == null) {
                continue;
            }
            String display = JsonNodes.str(tag, "x-displayName");
            if (display == null || display.isBlank()) {
                display = JsonNodes.str(tag, "description");
            }
            if (display != null && !display.isBlank()) {
                doc.tagDisplayNames.put(name, display.strip());
            }
        }

        JsonNode components = JsonNodes.obj(root, "components");
        for (var entry : JsonNodes.fields(JsonNodes.obj(components, "schemas"))) {
            doc.schemas.put(entry.getKey(),
                    SchemaReader.read(entry.getValue(), "#/components/schemas/" + entry.getKey(), entry.getKey()));
        }
        for (var entry : JsonNodes.fields(JsonNodes.obj(components, "requestBodies"))) {
            doc.componentRequestBodies.put(entry.getKey(), entry.getValue());
        }
        for (var entry : JsonNodes.fields(JsonNodes.obj(components, "parameters"))) {
            JsonNode param = entry.getValue();
            List<String> names = new ArrayList<>();
            if (param != null && param.isObject()) {
                String name = JsonNodes.str(param, "name");
                String in = JsonNodes.str(param, "in");
                if (name != null) {
                    names.add(in == null ? name : (in + ": " + name));
                }
            }
            doc.parameterNames.put(entry.getKey(), names);
        }

        for (var pathEntry : JsonNodes.fields(JsonNodes.obj(root, "paths"))) {
            String url = pathEntry.getKey();
            for (var opEntry : JsonNodes.fields(pathEntry.getValue())) {
                String method = opEntry.getKey().toUpperCase();
                if (!isHttpMethod(method)) {
                    continue;
                }
                JsonNode op = opEntry.getValue();
                ApiOperation operation = new ApiOperation();
                operation.path = url;
                operation.method = method;
                operation.operationId = JsonNodes.str(op, "operationId");
                operation.summary = JsonNodes.str(op, "summary");
                operation.tags.addAll(JsonNodes.strArr(op, "tags"));
                doc.usedTags.addAll(operation.tags);

                for (JsonNode param : JsonNodes.arr(op, "parameters")) {
                    String ref = JsonNodes.str(param, "$ref");
                    if (ref != null) {
                        operation.headerParameters.add(ref.substring(ref.lastIndexOf('/') + 1));
                        continue;
                    }
                    String name = JsonNodes.str(param, "name");
                    String in = JsonNodes.str(param, "in");
                    if ("header".equals(in)) {
                        operation.headerParameters.add(name);
                        continue;
                    }
                    operation.parameters.add(readParameter(name, param));
                }
                JsonNode body = JsonNodes.obj(op, "requestBody");
                if (body != null) {
                    String ref = JsonNodes.str(body, "$ref");
                    if (ref != null) {
                        String bodyRefName = ref.substring(ref.lastIndexOf('/') + 1);
                        operation.requestBodyRef = bodyRefName;
                        // $ref 指向 components.requestBodies：取出真实 requestBody 再解析 schema
                        JsonNode resolved = doc.componentRequestBodies.get(bodyRefName);
                        if (resolved != null) {
                            body = resolved;
                            ref = null;
                        }
                    }
                    if (ref != null) {
                        // $ref 未在 components.requestBodies 找到，保留名字（用于 package 归属）
                    } else {
                        operation.requestBody = readBodySchema(body, "#" + url + "/requestBody");
                        JsonNode content = JsonNodes.obj(body, "content");
                        if (content != null && content.size() > 0) {
                            JsonNode media = JsonNodes.obj(content, "application/json");
                            operation.requestMediaType = media != null ? "application/json"
                                    : content.fieldNames().next();
                            JsonNode example = media == null ? null : media.get("example");
                            if (example != null && !example.isNull()) {
                                operation.requestExample = example.toString();
                            }
                        }
                    }
                }
                JsonNode responses = JsonNodes.obj(op, "responses");
                for (var respEntry : JsonNodes.fields(responses)) {
                    String code = respEntry.getKey();
                    JsonNode resp = respEntry.getValue();
                    if (resp == null || !resp.isObject()) {
                        continue;
                    }
                    RawSchema schema = readBodySchema(resp, "#" + url + "/responses/" + code);
                    if (schema != null) {
                        operation.responses.put(code, schema);
                    }
                    // 标记二进制响应（PDF/PNG），client 生成时要走"不解析 JSON"的分支
                    JsonNode respContent = JsonNodes.obj(resp, "content");
                    if (code.startsWith("2") && respContent != null) {
                        for (var ct : JsonNodes.fields(respContent)) {
                            String mime = ct.getKey();
                            if (!mime.contains("json")) {
                                operation.binaryResponse = true;
                            }
                        }
                    }
                }
                doc.operations.add(operation);
            }
        }
        return doc;
    }

    private static RawSchema readBodySchema(JsonNode container, String pointer) {
        JsonNode content = JsonNodes.obj(container, "content");
        if (content == null) {
            return null;
        }
        JsonNode media = JsonNodes.obj(content, "application/json");
        if (media == null) {
            media = JsonNodes.obj(content, "application/*+json");
        }
        if (media == null && content.size() > 0) {
            media = content.elements().next();
        }
        return SchemaReader.read(JsonNodes.obj(media, "schema"), pointer, null);
    }

    /**
     * 读取一个非 header 参数（query / path / cookie）。
     *
     * <p>Performance API 的查询参数不在 JSON body 里，而是拼在 URL 上的，
     * 生成器需要知道它们的名字、位置与类型。</p>
     */
    private static ApiParameter readParameter(String name, JsonNode node) {
        ApiParameter p = new ApiParameter();
        p.name = name;
        p.in = JsonNodes.str(node, "in");
        p.required = node.path("required").asBoolean(false);
        // schema 可能是 $ref 或内联
        JsonNode schema = node.get("schema");
        if (schema != null) {
            p.schema = SchemaReader.read(schema, "#/parameters/" + name, null);
        }
        return p;
    }

    private static boolean isHttpMethod(String method) {
        return switch (method) {
            case "GET", "POST", "PUT", "PATCH", "DELETE", "HEAD", "OPTIONS", "TRACE" -> true;
            default -> false;
        };
    }

    /** 一个 path + method。 */
    public static final class ApiOperation {
        public String path;
        public String method;
        public String operationId;
        public String summary;
        public String requestBodyRef;
        public RawSchema requestBody;
        /** 请求体 media type；没有请求体时为 null。 */
        public String requestMediaType;
        /** 单条请求体示例的 JSON 原文；没有时为 null。用于生成 client 方法级示例。 */
        public String requestExample;
        /** 2xx 响应是否返回非 JSON（如 PDF/PNG 下载）。 */
        public boolean binaryResponse;
        public final List<String> tags = new ArrayList<>();
        public final List<String> headerParameters = new ArrayList<>();
        /**
         * 非 header 的参数（query / path / cookie）。
         *
         * <p>Ozon Seller API 的请求参数都在 JSON body 里，这个列表通常为空；
         * Performance API 用它传递查询条件与路径变量。</p>
         */
        public final List<ApiParameter> parameters = new ArrayList<>();
        /** 状态码 -> 响应 schema（含 $ref）。 */
        public final Map<String, RawSchema> responses = new LinkedHashMap<>();

        /** 是否成功响应（2xx）。 */
        public boolean isSuccess(String code) {
            return code.startsWith("2");
        }
    }

    /** 一个非 header 参数（query / path / cookie）。 */
    public static final class ApiParameter {
        /** 参数名（query 参数用原名，path 参数与 URL 中的占位符同名）。 */
        public String name;
        /** 位置：query / path / cookie。 */
        public String in;
        /** 是否必填。 */
        public boolean required;
        /** 参数的类型 schema（用于生成查询参数的类型）。 */
        public RawSchema schema;
    }
}
