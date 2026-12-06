package io.github.syttz.ozon4j.generator.doc;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.model.SpecDocument;
import io.github.syttz.ozon4j.generator.model.TypeMapper;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * 生成 Markdown 格式的接口文档。
 *
 * <p>与「swagger.html」的区别：这里是给 Java 使用者看的，每条接口都直接给出
 * <b>对应的 Java 调用代码</b>（子 Service 变量名 + 方法签名 + 请求/响应类型），
 * 复制即可运行。</p>
 *
 * <p>输出结构：</p>
 * <pre>
 *   docs/
 *   ├── README.md          总览：57 个服务、497 个接口的索引
 *   └── &lt;服务名&gt;.md        每个 tag 一个文件，含该服务的全部接口
 * </pre>
 */
public final class ApiDocGenerator {

    private final SpecDocument spec;
    private final TypeRegistry registry;
    private final TypeMapper typeMapper;
    public ApiDocGenerator(SpecDocument spec, TypeRegistry registry, TypeMapper typeMapper) {
        this.spec = spec;
        this.registry = registry;
        this.typeMapper = typeMapper;
    }

    /** 生成结果统计。 */
    public record Result(int files, int operations) {
    }

    /**
     * 生成全部文档。
     *
     * @param outputDir 输出目录（会被创建）
     */
    public Result writeTo(Path outputDir) throws IOException {
        Files.createDirectories(outputDir);

        // tag -> 该 tag 下的接口（保持文档顺序）
        Map<String, List<SpecDocument.ApiOperation>> byTag = new LinkedHashMap<>();
        for (SpecDocument.ApiOperation op : spec.operations) {
            List<String> tags = op.tags.isEmpty() ? List.of("未分类") : op.tags;
            for (String tag : tags) {
                byTag.computeIfAbsent(tag, k -> new ArrayList<>()).add(op);
            }
        }

        int files = 0;
        int operations = 0;
        for (var entry : byTag.entrySet()) {
            String tag = entry.getKey();
            List<SpecDocument.ApiOperation> ops = entry.getValue();
            Path file = outputDir.resolve(fileName(tag) + ".md");
            Files.writeString(file, renderService(tag, ops), StandardCharsets.UTF_8);
            files++;
            operations += ops.size();
        }

        Files.writeString(outputDir.resolve("README.md"), renderIndex(byTag), StandardCharsets.UTF_8);
        files++;
        return new Result(files, spec.operations.size());
    }

    // ------------------------------------------------------------------ 索引页

    private String renderIndex(Map<String, List<SpecDocument.ApiOperation>> byTag) {
        StringBuilder sb = new StringBuilder();
        sb.append("# Ozon Seller API 接口文档\n\n");
        sb.append("> 由 `ozon4j-generator` 自动生成，与 SDK 代码一一对应。\n");
        sb.append("> 文档版本：").append(nullToEmpty(spec.version)).append("\n\n");

        int totalOps = byTag.values().stream().mapToInt(List::size).sum();
        sb.append("共 **").append(byTag.size()).append("** 个服务、**")
                .append(spec.operations.size()).append("** 个接口");
        if (totalOps != spec.operations.size()) {
            sb.append("（同一条接口归入多个 tag 时会在各处重复出现，合计 ").append(totalOps).append(" 条）");
        }
        sb.append("。\n\n");

        sb.append("## 快速开始\n\n");
        sb.append("```java\n");
        sb.append("OzonClient client = new OzonClientImpl(OzonClientConfig.builder()\n");
        sb.append("        .clientId(\"你的 Client-Id\")\n");
        sb.append("        .apiKey(\"你的 Api-Key\")\n");
        sb.append("        .build());\n\n");
        sb.append("// 调用示例（详见各服务文档）\n");
        sb.append("V1SellerInfoResponse info = client.sellerInfoApi().sellerInfo();\n");
        sb.append("```\n\n");

        sb.append("## 服务列表\n\n");
        sb.append("| 服务 | 中文名 | 接口数 | Java 访问器 | 文档 |\n");
        sb.append("| --- | --- | ---: | --- | --- |\n");
        List<Map.Entry<String, List<SpecDocument.ApiOperation>>> sorted = new ArrayList<>(byTag.entrySet());
        sorted.sort((a, b) -> Integer.compare(b.getValue().size(), a.getValue().size()));
        for (var entry : sorted) {
            String tag = entry.getKey();
            sb.append("| ").append(escapeCell(tag))
                    .append(" | ").append(escapeCell(displayName(tag)))
                    .append(" | ").append(entry.getValue().size())
                    .append(" | {@code ").append(accessorName(tag)).append("}")
                    .append(" | [").append(fileName(tag)).append(".md](").append(fileName(tag)).append(".md) |\n");
        }
        sb.append('\n');

        sb.append("## 通用约定\n\n");
        sb.append("| 项 | 说明 |\n| --- | --- |\n");
        sb.append("| Base URL | `https://api-seller.ozon.ru` |\n");
        sb.append("| 认证 | 请求头 `Client-Id` + `Api-Key` |\n");
        sb.append("| 方法 | 绝大多数接口是 `POST`，只有 5 个是 `GET` |\n");
        sb.append("| 时间格式 | ISO 8601 UTC，形如 `2026-01-15T10:00:00Z`（详见各字段 Javadoc） |\n");
        sb.append("| 错误处理 | 失败抛 `OzonErrorException`，含 `getHttpStatus()` / `getError().getErrorCode()` |\n");
        sb.append("| 重试 | 429/5xx 自动重试，可用 `setMaxRetryTimes` 调整 |\n");
        return sb.toString();
    }

    // ------------------------------------------------------------------ 服务页

    private String renderService(String tag, List<SpecDocument.ApiOperation> ops) {
        StringBuilder sb = new StringBuilder();
        String display = displayName(tag);
        sb.append("# ").append(tag);
        if (!display.equals(tag)) {
            sb.append("（").append(display).append("）");
        }
        sb.append("\n\n");
        sb.append("> ").append(display).append("：该服务共 **").append(ops.size()).append("** 个接口。\n");
        sb.append("> Java 访问器：`client.").append(accessorName(tag)).append("()`\n\n");

        // 目录
        sb.append("## 接口列表\n\n");
        sb.append("| 方法 | 接口 | 说明 |\n| --- | --- | --- |\n");
        for (SpecDocument.ApiOperation op : ops) {
            sb.append("| `").append(op.method).append("` | [`").append(op.path).append("`](#")
                    .append(anchor(op)).append(") | ").append(escapeCell(shortSummary(op))).append(" |\n");
        }
        sb.append('\n');

        // 详情
        for (SpecDocument.ApiOperation op : ops) {
            renderOperation(sb, tag, op);
        }
        return sb.toString();
    }

    private void renderOperation(StringBuilder sb, String tag, SpecDocument.ApiOperation op) {
        sb.append("---\n\n");
        sb.append("## ").append(nullToEmpty(op.summary)).append("\n\n");

        sb.append("| 项 | 值 |\n| --- | --- |\n");
        sb.append("| 接口 | `").append(op.method).append(' ').append(op.path).append("` |\n");
        if (op.operationId != null) {
            sb.append("| OperationId | `").append(op.operationId).append("` |\n");
        }
        sb.append("| 服务 | `").append(tag).append("` |\n\n");

        // Java 调用代码
        sb.append("### Java 调用\n\n```java\n");
        sb.append(renderCallCode(tag, op));
        sb.append("```\n\n");

        // 请求参数
        RawSchema body = resolvedBody(op);
        if (body != null && !body.properties.isEmpty()) {
            sb.append("### 请求参数\n\n");
            sb.append("`").append(requestTypeName(tag, op)).append("`\n\n");
            sb.append("| 字段 | JSON 名 | 类型 | 必填 | 说明 |\n");
            sb.append("| --- | --- | --- | :---: | --- |\n");
            for (var prop : body.properties.entrySet()) {
                RawSchema ps = prop.getValue();
                sb.append("| `").append(prop.getKey()).append("` | `")
                        .append(prop.getKey()).append("` | ")
                        .append(escapeCell(typeName(ps, tag))).append(" | ")
                        .append(body.required.contains(prop.getKey()) ? "是" : "")
                        .append(" | ").append(escapeCell(shortSummaryOf(ps))).append(" |\n");
            }
            sb.append('\n');
        }

        // 响应
        List<String> successCodes = op.responses.keySet().stream().filter(op::isSuccess).toList();
        if (!successCodes.isEmpty()) {
            sb.append("### 响应\n\n");
            sb.append("返回类型：`").append(responseTypeName(tag, op)).append("`\n\n");
            for (String code : successCodes) {
                RawSchema rs = op.responses.get(code);
                if (rs != null && !rs.properties.isEmpty()) {
                    sb.append("| 字段 | JSON 名 | 类型 | 说明 |\n| --- | --- | --- | --- |\n");
                    for (var prop : rs.properties.entrySet()) {
                        RawSchema ps = prop.getValue();
                        sb.append("| `").append(prop.getKey()).append("` | `")
                                .append(prop.getKey()).append("` | ")
                                .append(escapeCell(typeName(ps, tag))).append(" | ")
                                .append(escapeCell(shortSummaryOf(ps))).append(" |\n");
                    }
                    sb.append('\n');
                }
            }
        }

        // 错误码
        List<String> errorCodes = op.responses.keySet().stream().filter(c -> !op.isSuccess(c)).toList();
        if (!errorCodes.isEmpty()) {
            sb.append("### 错误响应\n\n");
            sb.append("| 状态码 | 说明 |\n| --- | --- |\n");
            for (String code : errorCodes) {
                RawSchema rs = op.responses.get(code);
                sb.append("| ").append(code).append(" | ")
                        .append(escapeCell(rs == null ? "" : shortSummaryOf(rs))).append(" |\n");
            }
            sb.append('\n');
        }
    }

    /** 生成可直接复制运行的 Java 调用片段。 */
    private String renderCallCode(String tag, SpecDocument.ApiOperation op) {
        String responseType = responseTypeName(tag, op);
        String methodCall = "client." + accessorName(tag) + "()." + methodName(op) + "(";

        StringBuilder sb = new StringBuilder();
        sb.append("// 1) 构造 client（只需一次）\n");
        sb.append("OzonClient client = new OzonClientImpl(OzonClientConfig.builder()\n");
        sb.append("        .clientId(\"你的 Client-Id\")\n");
        sb.append("        .apiKey(\"你的 Api-Key\")\n");
        sb.append("        .build());\n\n");

        RawSchema body = resolvedBody(op);
        if (body != null && !body.properties.isEmpty()) {
            String reqType = requestTypeName(tag, op);
            sb.append("// 2) 构造请求\n");
            sb.append(reqType).append(" request = ").append(reqType).append(".builder()\n");
            int shown = 0;
            for (var prop : body.properties.entrySet()) {
                if (shown++ >= 3) {
                    sb.append("        // ... 其余字段见下方参数表\n");
                    break;
                }
                RawSchema ps = prop.getValue();
                sb.append("        .").append(prop.getKey()).append("(")
                        .append(exampleLiteral(ps)).append(")\n");
            }
            sb.append("        .build();\n\n");
            sb.append("// 3) 调用\n");
            sb.append(responseType).append(" response = ").append(methodCall).append("request);\n");
        } else {
            sb.append("// 2) 调用（无请求参数）\n");
            sb.append(responseType).append(" response = ").append(methodCall).append(");\n");
        }

        sb.append("\n// 失败时抛受检异常\n");
        sb.append("// try { ... } catch (OzonErrorException e) {\n");
        sb.append("//     e.getHttpStatus();  e.getError().getErrorCode();\n");
        sb.append("// }\n");
        return sb.toString();
    }

    // ------------------------------------------------------------------ 工具方法

    private String typeName(RawSchema schema, String tag) {
        try {
            return typeMapper.typeOf(schema, "doc").simpleName();
        } catch (RuntimeException e) {
            return "Object";
        }
    }

    /**
     * 展开 $ref 得到真正的请求体 schema。
     *
     * <p>{@code ApiOperation.requestBody} 在文档写 {@code $ref} 时是没有 properties 的引用节点，
     * 必须换到 components 里的真实 schema，否则会误判为"没有请求参数"。</p>
     */
    private RawSchema resolvedBody(SpecDocument.ApiOperation op) {
        RawSchema body = op.requestBody;
        if (body == null) {
            return null;
        }
        if (!body.properties.isEmpty()) {
            return body;
        }
        if (body.isRef()) {
            TypeRegistry.TypeInfo info = registry.infoOfSource(body.refName());
            if (info != null) {
                return info.schema;
            }
        }
        return body;
    }

    /** 请求体 Java 类型全名；无请求体返回 "void"。 */
    private String requestTypeName(String tag, SpecDocument.ApiOperation op) {
        // requestBodyRef 可能为空；优先从 requestBody 的 $ref 解析
        String refName = op.requestBodyRef;
        if (refName == null && op.requestBody != null && op.requestBody.isRef()) {
            refName = op.requestBody.refName();
        }
        if (refName != null) {
            TypeRegistry.TypeInfo info = registry.infoOfSource(refName);
            if (info != null) {
                return info.packageName + "." + info.className;
            }
        }
        // 内联对象：按 schema 反查
        if (op.requestBody != null) {
            TypeRegistry.TypeInfo info = registry.infoOf(op.requestBody);
            if (info != null) {
                return info.packageName + "." + info.className;
            }
        }
        return "Object";
    }

    /** 响应 Java 类型全名。 */
    private String responseTypeName(String tag, SpecDocument.ApiOperation op) {
        if (op.binaryResponse) {
            return "String（Base64）";
        }
        for (var entry : op.responses.entrySet()) {
            if (!op.isSuccess(entry.getKey())) {
                continue;
            }
            RawSchema rs = entry.getValue();
            if (rs == null) {
                continue;
            }
            if (rs.isRef()) {
                TypeRegistry.TypeInfo info = registry.infoOfSource(rs.refName());
                if (info != null) {
                    return info.packageName + "." + info.className;
                }
            }
            if (!rs.properties.isEmpty()) {
                TypeRegistry.TypeInfo info = registry.infoOf(rs);
                if (info != null) {
                    return info.packageName + "." + info.className;
                }
            }
            return "OzonHttpClient.Empty";
        }
        return "OzonHttpClient.Empty";
    }

    /** 生成一个符合字段类型的示例字面量。 */
    private String exampleLiteral(RawSchema schema) {
        if (schema == null) {
            return "null";
        }
        // $ref / 内联对象 / 枚举：不能用字符串占位，直接给 null 并提示
        if (schema.isRef()) {
            TypeRegistry.TypeInfo info = registry.infoOfSource(schema.refName());
            String simple = info == null ? "对象" : info.className;
            return simple + ".builder().build()";
        }
        if (schema.isEnum()) {
            TypeRegistry.TypeInfo info = registry.infoOf(schema);
            if (info != null) {
                var constants = io.github.syttz.ozon4j.generator.render.Javadocs.enumConstantNames(schema, Set.of());
                if (!constants.isEmpty()) {
                    return info.className + "." + constants.iterator().next();
                }
            }
            return "null";
        }
        if (schema.isObject()) {
            TypeRegistry.TypeInfo info = registry.infoOf(schema);
            return info == null ? "null" : info.className + ".builder().build()";
        }
        String type = schema.normalizedType();
        String format = schema.format == null ? "" : schema.format.trim().toLowerCase(java.util.Locale.ROOT);
        if ("integer".equals(type)) {
            return "123L";
        }
        if ("number".equals(type)) {
            return "0.0";
        }
        if ("boolean".equals(type)) {
            return "true";
        }
        if ("array".equals(type)) {
            return "List.of()";
        }
        if ("object".equals(type)) {
            return "Map.of()";
        }
        return switch (format) {
            case "date-time", "datetime", "timestamp" ->
                    "OffsetDateTime.parse(\"2026-01-15T10:00:00Z\")";
            case "date", "yyyy-mm-dd" -> "LocalDate.parse(\"2026-01-15\")";
            default -> "\"示例值\"";
        };
    }

    /** 与 client 生成保持一致的方法名。 */
    private static String methodName(SpecDocument.ApiOperation op) {
        if (op.operationId != null && !op.operationId.isBlank()) {
            String id = op.operationId;
            int idx = id.indexOf('_');
            String base = idx >= 0 ? id.substring(idx + 1) : id;
            return io.github.syttz.ozon4j.generator.util.Names.decapitalize(base);
        }
        return io.github.syttz.ozon4j.generator.util.Names.decapitalize(
                io.github.syttz.ozon4j.generator.util.Names.toClassName(op.path));
    }

    /** 与 client 生成保持一致的访问器名。 */
    /** tag 的简短中文名（来自顶层 tags 的 x-displayName）；没有时退回 tag 本身。 */
    private String displayName(String tag) {
        // 人工校对优先：x-displayName 是机器翻译，部分结果不可用
        String curated = ServiceDisplayNames.get(tag);
        if (curated != null) {
            return curated;
        }
        String display = spec.tagDisplayNames.get(tag);
        if (display == null || display.isBlank()) {
            return tag;
        }
        // description 兜底时只取首行
        String first = display.split("\n")[0].strip();
        return first.isEmpty() ? tag : first;
    }

    /** tag -> client 门面上的访问器名（与 ClientRenderer 的两步转换保持一致）。 */
    private static String accessorName(String tag) {
        return io.github.syttz.ozon4j.generator.client.ClientRenderer.accessorName(
                io.github.syttz.ozon4j.generator.client.ClientRenderer.serviceName(tag));
    }

    private static String anchor(SpecDocument.ApiOperation op) {
        String text = (op.summary == null ? op.operationId : op.summary);
        return slug(text == null ? op.path : text);
    }

    private static String slug(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toLowerCase(java.util.Locale.ROOT).toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            } else if (sb.length() > 0 && sb.charAt(sb.length() - 1) != '-') {
                sb.append('-');
            }
        }
        return sb.toString().replaceAll("-+$", "");
    }

    private static String fileName(String tag) {
        return slug(tag).isEmpty() ? "misc" : slug(tag);
    }

    /** 表格单元格：去掉换行与竖线，避免破坏表格结构。 */
    private static String escapeCell(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        String one = text.replace("\r", " ").replace("\n", " ").replace("|", "\\|").trim();
        return one.length() > 120 ? one.substring(0, 117) + "..." : one;
    }

    private static String shortSummary(SpecDocument.ApiOperation op) {
        if (op.summary != null && !op.summary.isBlank()) {
            return op.summary;
        }
        return op.path;
    }

    private static String shortSummaryOf(RawSchema schema) {
        if (schema == null || schema.description == null) {
            return "";
        }
        String first = schema.description.strip().split("\\n")[0];
        return first;
    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }
}
