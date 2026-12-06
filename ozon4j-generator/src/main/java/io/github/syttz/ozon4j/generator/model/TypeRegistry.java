package io.github.syttz.ozon4j.generator.model;

import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 类型登记表：把 OpenAPI 里每个 schema 映射到 Java 类型，负责类名规划、内联对象命名、归属根。
 *
 * <p>规划顺序（先规划再渲染，保证引用关系稳定、可复现）：</p>
 * <ol>
 *   <li>所有 components.schemas 按文档顺序建类，类名 = 去点去下划线后的驼峰；</li>
 *   <li>全局类名冲突（本 swagger 里只有 {@code money.Money} 与 {@code moneyMoney}）时，
 *       冲突各方改用"带原名前缀"的稳定别名；</li>
 *   <li>properties 里的内联 object / enum 建成 {@code 父类名 + 字段名驼峰} 的类，
 *       数组元素再加 {@code Item}；仍冲突就加数字后缀。</li>
 * </ol>
 * 每个内联类型记录 {@code rootSource}：它所在的 components schema，用于放进同一个包。
 */
public final class TypeRegistry {

    /** Java 类信息。 */
    public static final class TypeInfo {
        /** 原始 schema key；内联类型用 JSON 位置指针。 */
        public final String sourceName;
        /** Java 简单类名。 */
        public final String className;
        public final RawSchema schema;
        public final Kind kind;
        /** 所属的 components schema key；components 类型指向自己。 */
        public final String rootSource;
        public String packageName;

        TypeInfo(String sourceName, String className, RawSchema schema, Kind kind, String rootSource) {
            this.sourceName = sourceName;
            this.className = className;
            this.schema = schema;
            this.kind = kind;
            this.rootSource = rootSource;
        }

        @Override
        public String toString() {
            return packageName + "." + className + " [" + kind + ", source=" + sourceName + "]";
        }
    }

    public enum Kind {
        /** components.schemas 里有名字的类型。 */
        COMPONENT,
        /** 字段上内联出来的对象 / 枚举。 */
        INLINE
    }

    /** sourceName -> 类型，保留文档顺序。 */
    private final Map<String, TypeInfo> bySource = new LinkedHashMap<>();
    private final Map<RawSchema, TypeInfo> bySchema = new HashMap<>();
    /** 全局已占用的类名（保证生成的所有 import 不冲突）。 */
    /**
     * 已占用的类名，统一转小写比较：macOS/Windows 文件系统不区分大小写，
     * 两个只差大小写的类名会写进同一个 .java 文件（本 swagger 里 money.MoneySellerPrice 与 moneyMoneySellerPrice 就撞了）。
     */
    private final Set<String> usedClassNames = new HashSet<>();

    public static TypeRegistry plan(SpecDocument doc) {
        TypeRegistry registry = new TypeRegistry();
        registry.planComponents(doc);
        registry.planInlineTypes();
        return registry;
    }

    private TypeRegistry() {
    }

    public TypeInfo infoOf(RawSchema schema) {
        return schema == null ? null : bySchema.get(schema);
    }

    public TypeInfo infoOfSource(String sourceName) {
        return bySource.get(sourceName);
    }

    public Iterable<TypeInfo> all() {
        return bySource.values();
    }

    /** 内联 schema 的根 components key。 */
    public String rootKeyOf(String sourceName) {
        TypeInfo info = bySource.get(sourceName);
        return info == null ? sourceName : info.rootSource;
    }

    private void planComponents(SpecDocument doc) {
        // 第一轮确定基础名并统计重名
        Map<String, Integer> occurrences = new HashMap<>();
        Map<String, String> baseNameOf = new LinkedHashMap<>();
        for (RawSchema schema : doc.schemas.values()) {
            String base = Names.toClassName(schema.componentName);
            baseNameOf.put(schema.componentName, base);
            occurrences.merge(base, 1, Integer::sum);
        }
        for (RawSchema schema : doc.schemas.values()) {
            String base = baseNameOf.get(schema.componentName);
            String candidate = occurrences.get(base) > 1 ? Names.aliasedName(schema.componentName) : base;
            String name = allocate(candidate);
            register(new TypeInfo(schema.componentName, name, schema, Kind.COMPONENT, schema.componentName));
        }
    }

    private void planInlineTypes() {
        // 内联类型会不断追加到 bySource，用快照循环遍历层级
        int index = 0;
        while (index < bySource.size()) {
            TypeInfo info = new ArrayList<>(bySource.values()).get(index++);
            planChildren(info, info.className, info.schema);
        }
    }

    private void planChildren(TypeInfo parent, String parentClass, RawSchema schema) {
        for (var entry : schema.properties.entrySet()) {
            planNested(parent, parentClass + Names.toClassName(entry.getKey()), entry.getValue());
        }
    }

    /**
     * @param baseName 该节点成为类型时使用的名字；数组元素由调用方加上 Item 后缀
     */
    private void planNested(TypeInfo parent, String baseName, RawSchema schema) {
        if (schema == null || schema.isRef() || bySchema.containsKey(schema)) {
            return;
        }
        if (schema.isEnum() || schema.isObject()) {
            TypeInfo info = new TypeInfo(schema.pointer, allocate(baseName), schema, Kind.INLINE, parent.rootSource);
            register(info);
            planChildren(info, info.className, schema);
        } else if (schema.isArray() && schema.items != null) {
            // 数组元素是匿名对象：建一个 <父类><字段>Item 的类，并继续向下处理
            planNested(parent, baseName + "Item", schema.items);
        }
    }

    private void register(TypeInfo info) {
        usedClassNames.add(info.className);
        bySource.put(info.sourceName, info);
        bySchema.put(info.schema, info);
    }

    private String allocate(String base) {
        Set<String> lower = new HashSet<>();
        for (String used : usedClassNames) {
            lower.add(used.toLowerCase(java.util.Locale.ROOT));
        }
        String candidate = base;
        int n = 2;
        while (lower.contains(candidate.toLowerCase(java.util.Locale.ROOT))) {
            candidate = base + n++;
        }
        usedClassNames.add(candidate);
        return candidate;
    }
}
