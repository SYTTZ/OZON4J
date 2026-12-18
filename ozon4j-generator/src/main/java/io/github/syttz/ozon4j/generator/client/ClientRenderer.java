package io.github.syttz.ozon4j.generator.client;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.model.SpecDocument;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;
import io.github.syttz.ozon4j.generator.render.Javadocs;
import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * 从 paths 生成 client 子 Service 接口 + 门面分发。
 *
 * <p>结构采用「门面 + 多子 Service」的分层，
 * 但 method 是<b>生成的</b>而不是手写：57 个 tag → 57 个子接口，每个 operation 一个
 * {@code T} 方法（同步，失败抛 {@link io.github.syttz.ozon4j.core.error.OzonErrorException}）。</p>
 *
 * <pre>
 * io.github.syttz.ozon4j.core.api.OzonClient                 门面接口（绑定 + 子 Service 获取 + 通用兜底）
 * io.github.syttz.ozon4j.core.api.impl.OzonClientImpl        门面实现（OkHttp 异步）
 * io.github.syttz.ozon4j.core.api.fbs.FbsApi                 子 Service 接口
 * io.github.syttz.ozon4j.core.api.fbs.impl.FbsApiImpl        子 Service 实现
 * </pre>
 *
 * <p>生成时的类型选择规则：</p>
 * <ul>
 *   <li>请求体：{@code $ref} 时用 200 响应 vs 请求的对比来校验，避免出现 null 请求，
 *       例如 {@code /v1/product/certificate/product_status/list} 引用的其实是响应类型；</li>
 *   <li>响应体：{@code $ref} 原样引用；内联 {@code object} 用 {@code Map<String,Object>}；
 *       没有 schema 用 {@code Empty}（Ozon 有 41 个接口的成功响应没建模）；</li>
 *   <li>二进制响应（PDF/PNG）返回 {@code String}（Base64），与通用兜底一致。</li>
 * </ul>
 */
public final class ClientRenderer {

    /** 生成结果：相对路径 -> 文件内容。 */
    public record Output(String relativePath, String content) {
    }

    private final SpecDocument doc;
    private final TypeRegistry registry;
    private final String corePackage;
    /**
     * 生成代码引用的支持类包名（{@code OzonClientImplSupport} 所在包）。
     * 默认 {@code clientPackage + ".impl"}；生成第二种 API（如 Performance）时
     * 可指向已有实现 {@code io.github.syttz.ozon4j.core.impl}，避免重复生成支持类。
     */
    private final String supportPackage;

    public ClientRenderer(SpecDocument doc, TypeRegistry registry, String corePackage) {
        this(doc, registry, corePackage, corePackage + ".impl");
    }

    public ClientRenderer(SpecDocument doc, TypeRegistry registry, String corePackage, String supportPackage) {
        this.doc = doc;
        this.registry = registry;
        this.corePackage = corePackage;
        this.supportPackage = supportPackage;
    }

    /** tag -> 该 tag 下的 operations（保持文档顺序）。 */
    private Map<String, List<SpecDocument.ApiOperation>> groupByTag() {
        Map<String, List<SpecDocument.ApiOperation>> groups = new LinkedHashMap<>();
        for (SpecDocument.ApiOperation op : doc.operations) {
            String tag = op.tags.isEmpty() ? "Misc" : op.tags.get(0);
            groups.computeIfAbsent(tag, k -> new ArrayList<>()).add(op);
        }
        return groups;
    }

    private String tagPackageName(String tag) {
        // 与 model 的 PackageResolver 保持同一套缩写规则，保证 client 包与 model 包同名
        return io.github.syttz.ozon4j.generator.model.PackageResolver.shortPackageName(tag, 2);
    }

    /** client 自己管理的目录：{@code <clientOutput>/<clientPackage>/api}，--clean 只清这里。 */
    public static java.nio.file.Path clientBaseDir(java.nio.file.Path clientOutput, String clientPackage) {
        return clientOutput.resolve((clientPackage + ".api").replace('.', '/'));
    }

    public List<Output> render(String clientPackage) {
        List<Output> outputs = new ArrayList<>();
        Map<String, List<SpecDocument.ApiOperation>> groups = groupByTag();

        Set<String> usedPackages = new LinkedHashSet<>();
        Map<String, String> tagPackages = new LinkedHashMap<>();
        for (String tag : groups.keySet()) {
            // 极端情况下两个 tag 缩写成同一个包名：加数字后缀保证唯一（与 model 侧一致性检查见测试）
            String base = tagPackageName(tag);
            if (base.isEmpty() || usedPackages.contains(base)) {
                String full = io.github.syttz.ozon4j.generator.model.PackageResolver.shortPackageName(tag, Integer.MAX_VALUE);
                String candidate = usedPackages.contains(full) ? full + (usedPackages.size() + 1) : full;
                base = candidate;
            }
            usedPackages.add(base);
            tagPackages.put(tag, base);
        }

        String baseDir = clientPackage.replace('.', '/');
        for (var entry : groups.entrySet()) {
            String tag = entry.getKey();
            String pkg = tagPackages.get(tag);
            String serviceName = serviceName(tag);
            outputs.add(new Output(baseDir + "/" + pkg + "/" + serviceName + ".java",
                    renderServiceInterface(tag, pkg, clientPackage, serviceName, entry.getValue())));
            outputs.add(new Output(baseDir + "/" + pkg + "/impl/" + serviceName + "Impl.java",
                    renderServiceImpl(tag, pkg, clientPackage, serviceName, entry.getValue())));
        }
        outputs.add(new Output(baseDir + "/OzonClient.java",
                renderFacade(clientPackage, tagPackages)));
        outputs.add(new Output(baseDir + "/impl/OzonClientImpl.java",
                renderFacadeImpl(clientPackage, tagPackages)));
        return outputs;
    }

    /** 缩写词在白名单里时全大写，否则只保留首字母大写：FBS/FBO 保留，API 变成 Api 避免 {@code ...APIApi}。 */
    public static String serviceName(String tag) {
        StringBuilder sb = new StringBuilder();
        for (String word : Names.splitCamelWords(tag)) {
            if (ALL_CAPS_WORDS.contains(word.toUpperCase())) {
                sb.append(word.toUpperCase());
            } else {
                sb.append(Names.capitalize(word));
            }
        }
        String classNamePart = sb.length() == 0 ? "Misc" : sb.toString();
        if (classNamePart.endsWith("Api")) {
            return classNamePart;
        }
        return classNamePart + "Api";
    }

    /** 保留全大写的业务缩写；API/Http 等通用词转成 Api，避免出现 XXXAPIApi。 */
    private static final Set<String> ALL_CAPS_WORDS = Set.of(
            "FBS", "FBO", "FBP", "RFBS", "FBW", "ETGB", "SKU", "ID", "WWW", "B2B");

    /** 方法名：从 operationId 去掉 tag 前缀，例如 AccessAPI_RolesByToken -> rolesByToken。 */
    static String methodName(SpecDocument.ApiOperation op, String tag) {
        String id = op.operationId == null ? "" : op.operationId;
        String tagStem = tag.replace("&", "").replace("API", "Api");
        int sep = id.indexOf('_');
        if (sep >= 0) {
            String prefix = id.substring(0, sep);
            if (prefix.equalsIgnoreCase(tagStem) || prefix.equalsIgnoreCase(tag.replace("&", ""))) {
                id = id.substring(sep + 1);
            } else {
                // 前缀和 tag 对不上：保留完整方法名以免丢失信息
                id = id.substring(sep + 1);
            }
        }
        if (id.isBlank()) {
            id = op.path.replaceAll("[^A-Za-z0-9]+", " ");
        }
        String name = Names.decapitalize(Names.toFieldName(id));
        if (name.equals("value") && !id.isBlank()) {
            name = "call";
        }
        return name;
    }

    /**
     * 门面访问器名：APIkeyApi -> apiKeyApi，FBSApi -> fbsApi。
     * 纯首字母小写会得到 aPIkeyApi 这种难看的写法，这里把连续大写随首个单词一起处理。
     */
    public static String accessorName(String service) {
        // 手写扫描（正则的前瞻在 APIkey 这种"缩写+小写"边界上会匹配错位）：
        //   连续大写段，若后面紧跟"大写+小写"，则把最后一个大写让给下一个词
        //   APIkeyApi [API,key,Api] -> apiKeyApi
        //   FBSApi    [FBS,Api]     -> fbsApi
        //   FBSRFBSMarksApi [FBSRFBS,Marks,Api] -> fbsrfbsMarksApi（文档里 FBSRFBS 是连写）
        java.util.List<String> words = new java.util.ArrayList<>();
        int i = 0;
        int n = service.length();
        while (i < n) {
            char c = service.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                i++;
                continue;
            }
            int start = i;
            if (Character.isUpperCase(c)) {
                i++;
                while (i < n && Character.isUpperCase(service.charAt(i))) {
                    i++;
                }
                // 大写段结束后若还有内容，且当前小写，说明最后一个大写属于下一个词（除非整段只有 1 个字符）
                if (i < n && Character.isLowerCase(service.charAt(i)) && i - start > 1) {
                    i--;
                }
            } else {
                while (i < n && Character.isLowerCase(service.charAt(i))) {
                    i++;
                }
            }
            while (i < n && Character.isDigit(service.charAt(i))) {
                i++;
            }
            words.add(service.substring(start, i));
        }
        if (words.isEmpty()) {
            return Names.decapitalize(service);
        }
        StringBuilder sb = new StringBuilder(words.get(0).toLowerCase(java.util.Locale.ROOT));
        for (int k = 1; k < words.size(); k++) {
            sb.append(words.get(k));
        }
        String name = sb.toString();
        return Names.isJavaKeyword(name) ? name + "_" : name;
    }

    /** 方法需要的 Java 参数/返回类型。 */
    private record Signature(String responseType, String requestType, boolean hasRequest, boolean unsupported,
                             List<SpecDocument.ApiParameter> parameters) {
        /** 是否带有 query/path 参数。 */
        boolean hasParameters() {
            return parameters != null && !parameters.isEmpty();
        }
    }

    private Signature signatureOf(SpecDocument.ApiOperation op) {
        // query / path 参数（Performance API 用；Seller API 通常为空）
        List<SpecDocument.ApiParameter> params = new ArrayList<>();
        for (SpecDocument.ApiParameter p : op.parameters) {
            if ("query".equals(p.in) || "path".equals(p.in)) {
                params.add(p);
            }
        }
        // 响应
        RawSchema ok = op.responses.get("200");
        String responseType;
        if (op.binaryResponse) {
            // 直接返回原始字节（PDF/PNG），不做 Base64 转换，避免 33% 膨胀和二次解码
            responseType = "byte[]";
        } else if (ok == null || ok.isRef() == false && ok.properties.isEmpty()) {
            responseType = "OzonHttpClient.Empty";
        } else if (ok.isRef()) {
            TypeRegistry.TypeInfo info = registry.infoOfSource(ok.refName());
            responseType = info == null ? "OzonHttpClient.Empty" : infoFullName(info);
        } else if (!ok.properties.isEmpty()) {
            responseType = "Object";
        } else {
            responseType = "OzonHttpClient.Empty";
        }

        // 请求
        RawSchema body = op.requestBody;
        if (op.requestMediaType != null && !op.requestMediaType.contains("json")) {
            // multipart/form-data：由 MultipartBody 承载，使用者自己组装文件与文本分片
            if (op.requestMediaType.contains("multipart")) {
                return new Signature(responseType,
                        "io.github.syttz.ozon4j.core.http.MultipartBody", true, false, params);
            }
            return new Signature(responseType, null, false, true, params);
        }
        if (body == null) {
            return new Signature(responseType, null, false, false, params);
        }
        if (body.isRef()) {
            TypeRegistry.TypeInfo info = registry.infoOfSource(body.refName());
            if (info == null) {
                return new Signature(responseType, null, false, true, params);
            }
            // 文档 bug：请求体引用的其实是响应类型（certificate/product_status/list 等）
            if (info.className.toLowerCase().contains("response")) {
                return new Signature(responseType, null, false, true, params);
            }
            return new Signature(responseType, infoFullName(info), true, false, params);
        }
        if (!body.properties.isEmpty()) {
            // 内联 object：没有生成独立类（docs 未在 components 中声明），用 Map 兜底
            return new Signature(responseType, "java.util.Map<String, Object>", true, false, params);
        }
        return new Signature(responseType, null, false, false, params);
    }

    /** 全限定名 -> 登记 import 并返回简单名；已经是简单名（Object/String）时原样返回。 */
    private static String simpleName(Set<String> imports, String typeName) {
        if (typeName == null) {
            return "Object";
        }
        // 带泛型（Map<String, Object>）、外层类嵌套（OzonHttpClient.Empty）或简单名：原样返回
        int dot = typeName.lastIndexOf('.');
        if (dot < 0 || typeName.contains("<") || typeName.equals("OzonHttpClient.Empty")) {
            return typeName;
        }
        imports.add(typeName);
        return typeName.substring(dot + 1);
    }

    private static String infoFullName(TypeRegistry.TypeInfo info) {
        return info.packageName + "." + info.className;
    }

    // ---------------------------------------------------------------- 子 Service 接口

    private String renderServiceInterface(String tag, String pkg, String clientPackage, String serviceName,
                                          List<SpecDocument.ApiOperation> ops) {
        Set<String> imports = new TreeSet<>();
        Set<String> typeImports = new TreeSet<>();
        imports.add("io.github.syttz.ozon4j.core.error.OzonErrorException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClient");
        imports.add("java.io.IOException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClients");

        StringBuilder body = new StringBuilder();
        Set<String> usedNames = new LinkedHashSet<>(Set.of("eq", "hashCode", "toString", "getClass"));
        for (SpecDocument.ApiOperation op : ops) {
            Signature sig = signatureOf(op);
            String methodName = Names.uniqueName(methodName(op, tag), usedNames);
            usedNames.add(methodName);
            body.append(renderMethodDoc(op, sig));
            if (sig.unsupported()) {
                body.append("    @Deprecated\n");
            }
            body.append("    ").append(simpleName(typeImports, sig.responseType())).append(' ')
                    .append(methodName).append('(');
            body.append(paramDeclaration(sig, typeImports));
            body.append(") throws OzonErrorException, IOException;\n\n");
        }
        imports.addAll(typeImports);

        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", tag + " 相关接口（由 paths 生成）", List.of("共 " + ops.size() + " 个同步方法，失败抛 OzonErrorException。"));
        sb.append("public interface ").append(serviceName).append(" {\n\n");
        sb.append(body);
        sb.append("}\n");
        return renderFile(clientPackage + "." + pkg, imports, sb.toString());
    }

    private String renderMethodDoc(SpecDocument.ApiOperation op, Signature sig) {
        List<String> lines = new ArrayList<>();
        lines.add(op.method + " " + op.path);
        String deadNote = io.github.syttz.ozon4j.generator.doc.DeadEndpoints.note(op.path);
        if (deadNote != null) {
            lines.add("**该接口已在服务端下线**（HTTP 404 page not found）：" + deadNote + "。");
            lines.add("@deprecated " + deadNote + "，该接口在服务端已返回 404，请改用替代版本。");
        }
        if (op.requestMediaType != null && !op.requestMediaType.contains("json")) {
            if (op.requestMediaType.contains("multipart")) {
                lines.add("请求体是 multipart/form-data，用 {@code MultipartBody} 组装文件与文本分片。");
            } else {
                lines.add("注意：该接口请求体是 " + op.requestMediaType + "，本 SDK 暂不支持，调用固定返回失败。请用通用兜底自行组装。");
            }
        }
        lines.addAll(sig.requestType() != null && sig.requestType().contains("<Map")
                ? List.of("请求体在文档中是内联对象（未在 components 中声明），以 Map 传入。") : List.of());
        if (sig.responseType().equals("OzonHttpClient.Empty")) {
            lines.add("文档未声明成功响应结构，只关心成功/失败。");
        }
        if (sig.responseType().equals("String")) {
            lines.add("二进制响应（如 PDF/PNG），以 Base64 文本返回。");
        }
        if (sig.responseType().equals("Object")) {
            lines.add("文档中成功响应是内联对象，返回 Object。");
        }
        return doc(op.summary, lines);
    }

    private String doc(String summary, List<String> extra) {
        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "    ", Javadocs.summarize(summary), extra);
        return sb.toString();
    }

    // ---------------------------------------------------------------- 子 Service 实现

    private String renderServiceImpl(String tag, String pkg, String clientPackage, String serviceName,
                                     List<SpecDocument.ApiOperation> ops) {
        Set<String> imports = new TreeSet<>();
        Set<String> typeImports = new TreeSet<>();
        imports.add("io.github.syttz.ozon4j.core.error.OzonErrorException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClient");
        imports.add("java.io.IOException");
        imports.add(clientPackage + "." + pkg + "." + serviceName);

        String implName = serviceName + "Impl";
        StringBuilder body = new StringBuilder();
        Set<String> usedNames = new LinkedHashSet<>(Set.of("eq", "hashCode", "toString", "getClass"));
        for (SpecDocument.ApiOperation op : ops) {
            Signature sig = signatureOf(op);
            String methodName = Names.uniqueName(methodName(op, tag), usedNames);
            usedNames.add(methodName);
            body.append("    @Override\n");
            body.append("    public ").append(simpleName(typeImports, sig.responseType())).append(' ')
                    .append(methodName).append('(');
            body.append(paramDeclaration(sig, typeImports));
            body.append(") throws OzonErrorException, IOException {\n");
            if (sig.unsupported()) {
                body.append("        return OzonClientImplSupport.unsupported(\"").append(escape(op.method + " " + op.path)).append("\");\n");
            } else if (sig.hasParameters()) {
                // 有 query / path 参数：拼 URL 后交给通用执行器
                body.append("        return httpClient.").append("GET".equals(op.method) ? "get" : "post")
                        .append("(").append(buildUrlExpression(op, sig)).append(", ");
                if ("GET".equals(op.method)) {
                    body.append(responseClassLiteral(sig.responseType())).append(");\n");
                } else {
                    body.append(sig.hasRequest() ? "request" : "null").append(", ")
                            .append(responseClassLiteral(sig.responseType())).append(");\n");
                }
            } else if ("GET".equals(op.method) && !sig.hasRequest()) {
                // GET 走 httpClient.get（Ozon 只有 5 个 GET 且都无请求体）
                body.append("        return httpClient.get(\"").append(escape(op.path)).append("\", ")
                        .append(responseClassLiteral(sig.responseType())).append(");\n");
            } else {
                // POST：经 RequestExecutor 执行
                body.append("        return newRequestExecutor(").append(responseClassLiteral(sig.responseType()))
                        .append(").execute(\"").append(escape(op.path)).append("\", ")
                        .append(sig.hasRequest() ? "request" : "null").append(");\n");
            }
            body.append("    }\n\n");
        }

        // 支持类在 core.impl，不在 api 包下
        imports.add(supportPackage + ".OzonClientImplSupport");
        imports.addAll(typeImports);
        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", serviceName + " 的默认实现（OkHttp 异步）", null);
        sb.append("public class ").append(implName).append(" implements ").append(serviceName).append(" {\n\n");
        sb.append("    private final OzonHttpClient httpClient;\n\n");
        sb.append("    public ").append(implName).append("(OzonHttpClient httpClient) {\n");
        sb.append("        this.httpClient = httpClient;\n");
        sb.append("    }\n\n");
        sb.append("    /** 每次调用创建一个执行器（无状态）。 */\n");
        sb.append("    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {\n");
        sb.append("        return httpClient.newExecutor(type);\n");
        sb.append("    }\n\n");
        sb.append(body);
        sb.append("}\n");
        return renderFile(clientPackage + "." + pkg + ".impl", imports, sb.toString());
    }

    /**
     * 生成参数声明：request 参数在前，然后是 query / path 参数。
     *
     * <p>query 参数的类型：string → String，integer → Integer，array → List&lt;String&gt;。
     * path 参数用 String。</p>
     */
    private static String paramDeclaration(Signature sig, Set<String> typeImports) {
        StringBuilder sb = new StringBuilder();
        if (sig.hasRequest()) {
            sb.append(simpleName(typeImports, sig.requestType())).append(" request");
        }
        if (sig.hasParameters()) {
            for (SpecDocument.ApiParameter p : sig.parameters()) {
                String type = javaTypeOf(p);
                if (type.startsWith("List<")) {
                    typeImports.add("java.util.List");
                }
                if (sb.length() > 0) sb.append(", ");
                sb.append(type).append(' ').append(validParamName(p.name));
            }
        }
        return sb.toString();
    }

    /** 参数 Java 类型（query 按 schema，path 一律 String）。 */
    private static String javaTypeOf(SpecDocument.ApiParameter p) {
        if ("path".equals(p.in)) {
            return "String";
        }
        RawSchema sc = p.schema;
        if (sc == null) {
            return "String";
        }
        String t = sc.type == null ? "string" : sc.type.toLowerCase();
        return switch (t) {
            case "integer" -> "Long";
            case "number" -> "Double";
            case "boolean" -> "Boolean";
            case "array" -> sc.items != null && "string".equals(sc.items.type) ? "List<String>"
                    : sc.items != null && "integer".equals(sc.items.type) ? "List<Long>" : "List<String>";
            default -> "String";
        };
    }

    /** 参数名转成合法 Java 标识符。 */
    private static String validParamName(String name) {
        // timeBounds.from → timeBoundsFrom；campaignIds 保持不变
        String s = name.replace(".", "_").replace("-", "_");
        if (s.isEmpty()) return "p";
        if (Character.isDigit(s.charAt(0))) s = "p" + s;
        return s;
    }

    /**
     * 生成拼接 URL 的表达式：path 占位符替换为参数值，query 参数追加到 URL。
     *
     * <pre>
     * UrlBuilder.query("/api/client/campaign/" + UrlBuilder.encode(campaignId), "page", page, "pageSize", pageSize)
     * </pre>
     */
    private static String buildUrlExpression(SpecDocument.ApiOperation op, Signature sig) {
        // ---- path：把 {xxx} 换成 " + UrlBuilder.encode(xxx) + "
        StringBuilder pathExpr = new StringBuilder();
        String tmpl = op.path;
        int i = 0;
        boolean hasPlaceholder = false;
        while (i < tmpl.length()) {
            int open = tmpl.indexOf('{', i);
            if (open < 0) {
                pathExpr.append(tmpl.substring(i));
                break;
            }
            pathExpr.append(tmpl.substring(i, open));
            int close = tmpl.indexOf('}', open);
            if (close < 0) {
                pathExpr.append(tmpl.substring(open));
                break;
            }
            hasPlaceholder = true;
            String name = tmpl.substring(open + 1, close);
            // 生成 Java 源码里的字符串拼接：\" + UrlBuilder.encode(xxx) + \"
            pathExpr.append("\" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(")
                    .append(validParamName(name))
                    .append(") + \"");
            i = close + 1;
        }
        String javaPath = hasPlaceholder
                ? "\"" + pathExpr + "\""
                : "\"" + tmpl + "\"";

        // ---- query：成对的 (name, value) 参数
        StringBuilder queryArgs = new StringBuilder();
        for (SpecDocument.ApiParameter p : sig.parameters()) {
            if (!"query".equals(p.in)) continue;
            if (queryArgs.length() > 0) queryArgs.append(", ");
            queryArgs.append("\"").append(escape(p.name)).append("\", ")
                    .append(validParamName(p.name));
        }
        if (queryArgs.length() == 0) {
            return "io.github.syttz.ozon4j.core.http.UrlBuilder.path(" + javaPath + ")";
        }
        return "io.github.syttz.ozon4j.core.http.UrlBuilder.query(" + javaPath + ", " + queryArgs + ")";
    }

    /** path 占位符对应的 Java 表达式：UrlBuilder.encode(xxx)。 */
    private static String UrlBuilderCall(String name) {
        return " + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(" + validParamName(name) + ") + ";
    }

    /** 返回类型的 Class 字面量；类型带包名时用 {@code Xxx.class}。 */
    private static String responseClassLiteral(String responseType) {
        if (responseType.equals("String")) {
            return "String.class";
        }
        if (responseType.equals("Object")) {
            return "Object.class";
        }
        if (responseType.equals("OzonHttpClient.Empty")) {
            return "OzonHttpClient.Empty.class";
        }
        return responseType + ".class";
    }

    // ---------------------------------------------------------------- 门面

    private String renderFacade(String clientPackage, Map<String, String> tagPackages) {
        Set<String> imports = new TreeSet<>();
        StringBuilder body = new StringBuilder();
        for (var e : tagPackages.entrySet()) {
            String service = serviceName(e.getKey());
            imports.add(clientPackage + "." + e.getValue() + "." + service);
            body.append("    /** ").append(escape(e.getKey())).append(" */\n");
            body.append("    ").append(service).append(' ').append(accessorName(service)).append("();\n\n");
        }

        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", "Ozon Seller API 客户端门面",
                List.of("获取子 Service：" + tagPackages.size() + " 个领域；通用兜底 post/get 支持文档中尚未封装的接口。"));
        sb.append("public interface OzonClient extends AutoCloseable {\n\n");
        sb.append(body);
        sb.append("    // ------------------------------------------------------------------ 通用兜底\n\n");
        sb.append("    /**\n     * 通用 POST：请求体任意对象（POJO / Map / JSON 字符串），以 responseType 解析成功响应。\n")
                .append("     * 用于 Ozon 新增但本 SDK 尚未生成方法的接口。\n     */\n");
        sb.append("    <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException;\n\n");
        sb.append("    /** 通用 POST：只关心成功/失败（文档中成功响应未声明结构时）。 */\n");
        sb.append("    OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException;\n\n");
        sb.append("    /** 通用 POST：返回原始响应文本，自行解析。 */\n");
        sb.append("    String postRaw(String path, Object body) throws OzonErrorException;\n\n");
        sb.append("    // ------------------------------------------------------------------ 运行时配置\n\n");
        sb.append("    /** 设置重试次数，对后续调用生效。 */\n");
        sb.append("    void setMaxRetryTimes(int maxRetryTimes);\n\n");
        sb.append("    /** 设置指数退避基准毫秒。 */\n");
        sb.append("    void setRetrySleepMillis(long retrySleepMillis);\n\n");
        sb.append("    /** 当前使用的 HTTP 实现。 */\n");
        sb.append("    io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind();\n\n");
        sb.append("    /** 关闭底层连接池。 */\n");
        sb.append("    @Override\n");
        sb.append("    void close();\n");
        sb.append("}\n");
        imports.add("io.github.syttz.ozon4j.core.error.OzonErrorException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClient");
        imports.add("java.io.IOException");
        return renderFile(clientPackage, imports, sb.toString());
    }

    private String renderFacadeImpl(String clientPackage, Map<String, String> tagPackages) {
        Set<String> imports = new TreeSet<>();
        imports.add(clientPackage + ".OzonClient");
        imports.add("io.github.syttz.ozon4j.core.config.OzonClientConfig");
        imports.add("io.github.syttz.ozon4j.core.error.OzonErrorException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClient");
        imports.add("java.io.IOException");
        imports.add("io.github.syttz.ozon4j.core.http.OzonHttpClients");

        StringBuilder fields = new StringBuilder();
        StringBuilder init = new StringBuilder();
        StringBuilder body = new StringBuilder();
        for (var e : tagPackages.entrySet()) {
            String service = serviceName(e.getKey());
            imports.add(clientPackage + "." + e.getValue() + "." + service);
            imports.add(clientPackage + "." + e.getValue() + ".impl." + service + "Impl");
            String field = accessorName(service);
            fields.append("    private final ").append(service).append(' ').append(field).append(";\n");
            init.append("        this.").append(field).append(" = new ").append(service).append("Impl(executor);\n");
            body.append("    @Override\n");
            body.append("    public ").append(service).append(' ').append(field).append("() {\n");
            body.append("        return ").append(field).append(";\n");
            body.append("    }\n\n");
        }

        StringBuilder sb = new StringBuilder();
        Javadocs.append(sb, "", "OzonClient 的默认实现：OkHttp 异步 + Result 返回，失败不抛异常。", null);
        sb.append("public class OzonClientImpl implements OzonClient {\n\n");
        sb.append("    private final OzonHttpClient executor;\n");
        sb.append(fields).append('\n');
        sb.append("    public OzonClientImpl(OzonClientConfig config) {\n");
        // 按 ozon.http-client 配置选择实现（默认 JDK_HTTP）
        sb.append("        this(OzonHttpClients.create(config));\n");
        sb.append("    }\n\n");
        sb.append("    /** 直接传入自定义实现（自定义代理/连接池/SSLContext 时使用）。 */\n");
        sb.append("    public OzonClientImpl(io.github.syttz.ozon4j.core.http.OzonHttpClient executor) {\n");
        sb.append("        this.executor = executor;\n");
        sb.append(init);
        sb.append("    }\n\n");
        sb.append(body);
        sb.append("    // ------------------------------------------------------------------ 通用兜底\n\n");
        sb.append("    @Override\n");
        sb.append("    public <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException {\n");
        sb.append("        return executor.post(path, body, responseType);\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException {\n");
        sb.append("        return executor.post(path, body);\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public String postRaw(String path, Object body) throws OzonErrorException {\n");
        sb.append("        return executor.postRaw(path, body);\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public void setMaxRetryTimes(int maxRetryTimes) {\n");
        sb.append("        executor.setMaxRetryTimes(maxRetryTimes);\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public void setRetrySleepMillis(long retrySleepMillis) {\n");
        sb.append("        executor.setRetrySleepMillis(retrySleepMillis);\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind() {\n");
        sb.append("        return executor.kind();\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public void close() {\n");
        sb.append("        executor.close();\n");
        sb.append("    }\n");
        sb.append("}\n");
        return renderFile(clientPackage + ".impl", imports, sb.toString());
    }

    private static String renderFile(String pkg, Set<String> imports, String body) {
        return io.github.syttz.ozon4j.generator.render.PojoRenderer.renderFile(pkg, imports, body);
    }

    private static String escape(String s) {
        return io.github.syttz.ozon4j.generator.render.Escape.javaString(s);
    }
}
