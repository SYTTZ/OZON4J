package io.github.syttz.ozon4j.generator.model;

import io.github.syttz.ozon4j.generator.util.Names;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Java 类型推导。
 *
 * <p>swagger.json 里出现过的各种写法与这里的映射：</p>
 * <pre>
 *   integer/int32          -> Integer
 *   integer/int64, uint64  -> Long        （Ozon 的 ID 都是 int64）
 *   integer(无 format)      -> Long        （保守取大）
 *   number/double|float    -> Double
 *   string/date-time       -> OffsetDateTime  （示例值形如 2026-02-18T09:54:23.296Z，必须用 OffsetDateTime）
 *   string/byte            -> byte[]           （with @JsonFormat(shape = STRING) 便于使用）
 *   string/int64, uint64   -> Long          （文档把数字写成了字符串格式）
 *   string(其它)           -> String
 *   boolean                -> Boolean
 *   array / array of strings -> List&lt;...&gt;
 *   object / $ref          -> 引用类
 *   enum                   -> 枚举引用类
 * </pre>
 * 所有类型一律使用包装类：Ozon 接口大量字段"可空"，基本类型的 NPE 风险不值得省这点空间。
 */
public final class TypeMapper {

    /** 一个 Java 类型表达式 + 需要 import 的全限定名。 */
    public record JavaType(String simpleName, Set<String> imports) {
        public static JavaType of(String simpleName, String... imports) {
            return new JavaType(simpleName, new LinkedHashSet<>(Set.of(imports)));
        }
    }

    private final TypeRegistry registry;

    public TypeMapper(TypeRegistry registry) {
        this.registry = registry;
    }

    /** 计算字段/schema 对应的 Java 类型。contextPackage 用于决定是否要写 import。 */
    public JavaType typeOf(RawSchema schema, String contextPackage) {
        if (schema == null) {
            return JavaType.of("Object");
        }
        if (schema.isRef()) {
            return referenceType(schema.refName(), contextPackage);
        }
        if (schema.isMapLike()) {
            // 没有 properties 的 object（含纯 type:object）：用 Map 保留任意键值，比空 POJO 更安全
            return JavaType.of("Map<String, Object>", "java.util.Map");
        }
        if (schema.isEnum() || schema.isObject()) {
            TypeRegistry.TypeInfo info = registry.infoOf(schema);
            if (info != null) {
                return referenceType(info.sourceName, contextPackage);
            }
            return JavaType.of("Object");
        }
        if (schema.isArray()) {
            JavaType item = typeOf(schema.items, contextPackage);
            Set<String> imports = new LinkedHashSet<>(item.imports());
            imports.add("java.util.List");
            return new JavaType("List<" + boxed(item.simpleName()) + ">", imports);
        }
        String type = schema.normalizedType();
        String format = schema.format == null ? "" : schema.format.trim().toLowerCase();
        if (type == null) {
            // properties 为空、也没有 type 的空 schema：只能给 Object
            return JavaType.of("Object");
        }
        switch (type) {
            case "integer" -> {
                return switch (format) {
                    case "int32", "int16", "int8", "short", "byte" -> JavaType.of("Integer");
                    default -> JavaType.of("Long");
                };
            }
            case "number" -> {
                return JavaType.of("Double");
            }
            case "boolean" -> {
                return JavaType.of("Boolean");
            }
            case "object" -> {
                // 没有 properties 的 object：保留 Map 结构，避免丢字段
                return JavaType.of("Map<String, Object>", "java.util.Map");
            }
            default -> {
                return stringType(format);
            }
        }
    }

    private JavaType stringType(String format) {
        return switch (format) {
            case "date-time", "datetime", "timestamp" -> JavaType.of("OffsetDateTime", "java.time.OffsetDateTime");
            case "date", "yyyy-mm-dd" -> JavaType.of("LocalDate", "java.time.LocalDate");
            case "byte" -> JavaType.of("byte[]");
            case "int64", "uint64", "int32", "uint32" -> JavaType.of("Long");
            case "double" -> JavaType.of("Double");
            default -> JavaType.of("String");
        };
    }

    private JavaType referenceType(String sourceName, String contextPackage) {
        TypeRegistry.TypeInfo info = registry.infoOfSource(sourceName);
        if (info == null) {
            // 文档里引用了不存在的 schema：降级为 Object 而不是让生成失败
            return JavaType.of("Object");
        }
        boolean samePackage = info.packageName != null && info.packageName.equals(contextPackage);
        if (samePackage) {
            return JavaType.of(info.className);
        }
        // 不用单类型 import：Ozon 里存在大量所有类都叫 Xxx.java 的分包，
        // 用全限定名最稳（字段声明/List 泛型参数里都合法）
        return JavaType.of(info.packageName + "." + info.className);
    }

    /** 泛型参数需要包装类型；byte[] 本身是合法的泛型参数，不能被 cap 成 Byte[]。 */
    private static String boxed(String simpleName) {
        return switch (simpleName) {
            case "byte[]" -> "byte[]";
            case "int" -> "Integer";
            case "long" -> "Long";
            case "double" -> "Double";
            case "boolean" -> "Boolean";
            default -> simpleName;
        };
    }
}
