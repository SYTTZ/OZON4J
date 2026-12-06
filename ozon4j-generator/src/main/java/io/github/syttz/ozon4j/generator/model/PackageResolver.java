package io.github.syttz.ozon4j.generator.model;

import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * 按 operation 的 tag 给类分包（例如 {@code io.github.syttz.ozon4j.model.fbs}）。
 *
 * <p>算法：</p>
 * <ol>
 *   <li>只使用 paths 里真实出现过的 tag（{@code tags} 声明里有一半是纯文档页面，如 "BetaIntro"）；</li>
 *   <li>tag 名按 camelCase 拆词，取前 2 个单词、小写、去掉缩写词里的多余大写，
 *       {@code Prices&StocksAPI -> pricesstocks}，{@code FBSWarehouseSetup -> fbswarehouse}；
 *       去符号后彼此冲突的 tag 自动回退到完整词序；</li>
 *   <li>从每个 operation 的响应/请求体出发做闭包，把这个 schema 可达的所有类型都归到该 tag 的包；</li>
 *   <li>同一个 schema 被多个 tag 引用时归给第一个（按文档顺序，稳定）；</li>
 *   <li>没有被任何 operation 引用到的 schema 放进 {@code shared} 包（但本 swagger 中
 *       request 类都是从 requestBody 出发可达的，实际漏网极少）。</li>
 * </ol>
 */
public final class PackageResolver {

    private final Map<String, String> tagPackages;
    /** components schema key -> 相对包名（不含 basePackage），便于测试与排查。 */
    private final Map<String, String> rootPackages = new LinkedHashMap<>();
    private String basePackage;
    private final Map<String, String> reachableFrom = new LinkedHashMap<>();
    private final Map<String, RawSchema> schemas;

    private PackageResolver(SpecDocument doc, Map<String, String> tagPackages) {
        this.tagPackages = tagPackages;
        this.schemas = doc.schemas;
    }

    /**
     * @param basePackage 例如 {@code io.github.syttz.ozon4j.model}
     * @param sharedPackage 无 tag 归属的类放这里（例如 {@code shared}）
     */
    public static PackageResolver resolve(SpecDocument doc, String basePackage, String sharedPackage) {
        Map<String, String> tagPackages = computeTagPackages(doc);
        PackageResolver resolver = new PackageResolver(doc, tagPackages);
        resolver.basePackage = basePackage;
        resolver.assignByOperations(doc);
        resolver.assignRest(sharedPackage);
        return resolver;
    }

    /** 某个 components schema 应该落在哪个包。 */
    public Map<String, String> tagPackages() {
        return tagPackages;
    }

    /** components schema key -> package。 */
    public Map<String, String> rootPackages() {
        return rootPackages;
    }

    /** components schema key -> 让它进这个包的第一个 operation（tag/方法），用于统计和排查。 */
    public Map<String, String> reachableFrom() {
        return reachableFrom;
    }

    /**
     * 把 root 的包归属写到每个 {@link TypeRegistry.TypeInfo} 上。
     * 类名全局唯一由 {@link TypeRegistry} 保证，这里不再处理同包重名。
     */
    public void applyTo(TypeRegistry registry) {
        for (TypeRegistry.TypeInfo info : registry.all()) {
            String relative = rootPackages.get(info.rootSource);
            info.packageName = relative == null ? null : basePackage + "." + relative;
        }
    }

    private static Map<String, String> computeTagPackages(SpecDocument doc) {
        Map<String, String> result = new LinkedHashMap<>();
        Set<String> taken = new TreeSet<>();
        for (String tag : new LinkedHashSet<>(doc.usedTags)) {
            // 前 2 个单词通常就够区分（DeliveryFBS / DeliveryFBSMarks -> deliveryfbs 会撞，后一个回退到完整名）
            String name = shortPackageName(tag, 2);
            if (name.isEmpty() || taken.contains(name)) {
                name = shortPackageName(tag, Integer.MAX_VALUE);
            }
            // 名字冲突时加稳定数字后缀，保证分包可复现
            if (name.isEmpty() || taken.contains(name)) {
                String base = name.isEmpty() ? "group" : name;
                int n = 2;
                while (taken.contains(base + n)) {
                    n++;
                }
                name = base + n;
            }
            taken.add(name);
            result.put(tag, name);
        }
        return result;
    }

    /** 取 tag 的前 wordCount 个词，小写拼接。 */
    public static String shortPackageName(String tag, int wordCount) {
        List<String> words = Names.splitCamelWords(tag);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(wordCount, words.size()); i++) {
            sb.append(words.get(i));
        }
        return toPackageSegment(sb.toString());
    }

    static String toPackageSegment(String raw) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (Character.isLetterOrDigit(c) && c < 128) {
                sb.append(Character.toLowerCase(c));
            }
        }
        String name = sb.toString();
        if (name.isEmpty()) {
            return "";
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0)) || Names.isJavaKeyword(name)) {
            name = "p_" + name;
        }
        return name.toLowerCase(Locale.ROOT);
    }

    private void assignByOperations(SpecDocument doc) {
        for (SpecDocument.ApiOperation op : doc.operations) {
            String tag = op.tags.isEmpty() ? "shared" : op.tags.get(0);
            String pkg = tagPackages.getOrDefault(tag, "shared");
            String origin = tag + "/" + op.method + " " + op.path;
            List<String> roots = new ArrayList<>();
            for (RawSchema response : op.responses.values()) {
                if (response.isRef()) {
                    roots.add(response.refName());
                }
            }
            // requestBody 可能是内联 schema（本 swagger 有 463 个），要递归找它里面的 $ref，
            // 不能只看 requestBodyRef，否则大量请求体会被误判为"未被引用"
            if (op.requestBodyRef != null) {
                roots.add(op.requestBodyRef);
            }
            if (op.requestBody != null) {
                roots.addAll(refsOf(op.requestBody));
            }
            for (String root : roots) {
                markReachable(root, pkg, origin);
            }
        }
    }

    private void markReachable(String root, String pkg, String origin) {
        if (root == null || !schemas.containsKey(root)) {
            return;
        }
        if (rootPackages.containsKey(root)) {
            return;
        }
        rootPackages.put(root, pkg);
        reachableFrom.put(root, origin);
        RawSchema schema = schemas.get(root);
        for (String child : refsOf(schema)) {
            markReachable(child, pkg, origin);
        }
    }

    private void assignRest(String sharedPackage) {
        for (String key : schemas.keySet()) {
            if (!rootPackages.containsKey(key)) {
                rootPackages.put(key, sharedPackage);
            }
        }
    }

    /** 递归收集 schema 里所有 $ref（含内联对象）。 */
    private static List<String> refsOf(RawSchema schema) {
        List<String> result = new ArrayList<>();
        collectRefs(schema, result, 0);
        return result;
    }

    private static void collectRefs(RawSchema schema, List<String> out, int depth) {
        if (schema == null || depth > 32) {
            return;
        }
        if (schema.isRef()) {
            out.add(schema.refName());
            return;
        }
        for (RawSchema property : schema.properties.values()) {
            collectRefs(property, out, depth + 1);
        }
        collectRefs(schema.items, out, depth + 1);
    }
}
