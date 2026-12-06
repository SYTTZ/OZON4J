package io.github.syttz.ozon4j.generator.util;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * 命名转换工具：把 OpenAPI 里各种不规范的 schema 名 / 字段名转成合法 Java 标识符。
 *
 * <p>swagger.json 里实际出现过的形态：</p>
 * <pre>
 *   v1PostingFbsSplitRequest                -> v1PostingFbsSplitRequest（首字母保持小写）
 *   money.Money                             -> moneyMoney
 *   notification.v1.X.NotificationType.Type.Enum -> notificationV1XNotificationTypeTypeEnum
 *   Prices&amp;StocksAPI / '%' 等非法字符       -> 直接丢弃
 *   @type                                   -> atType
 *   3d_model                                -> n3dModel
 *   model.model / model.Model               -> 去符号后同名，需要带上原名前缀区分
 * </pre>
 */
public final class Names {

    /** 别名中保留原名前缀的长度上限，避免类名过长。 */
    private static final int ALIAS_PREFIX_MAX = 40;

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
            "volatile", "while", "true", "false", "null", "var", "record", "yield", "sealed", "permits",
            "non-sealed", "_");

    /** Object 的成员方法名，用作字段会生成非法 getter/setter。 */
    private static final Set<String> OBJECT_METHODS = Set.of(
            "getClass", "hashCode", "equals", "toString", "clone", "finalize", "notify", "notifyAll", "wait");

    private Names() {
    }

    public static boolean isJavaKeyword(String s) {
        return JAVA_KEYWORDS.contains(s);
    }

    public static boolean isObjectMember(String s) {
        return OBJECT_METHODS.contains(s);
    }

    /**
     * 类名：按 '.' '/' 分段后做驼峰拼接，首字母大写，其它非法字符丢弃。
     * 注意 {@code money.Money -> Money}，与 {@code moneyMoney} 不同，用于"去符号后撞名"时区分来源。
     */
    public static String toClassName(String raw) {
        StringBuilder sb = new StringBuilder();
        // 只去掉非法字符，不改变内部大小写：money.Money -> MoneyMoney，与 sourceName 一致
        for (String segment : raw.split("[./]+")) {
            sb.append(identifier(segment));
        }
        String name = sb.length() == 0 ? "UnnamedType" : sb.toString();
        // 首字母大写；v1/Fbs 这类内部词不动，money.Money -> MoneyMoney
        if (!name.isEmpty()) {
            name = Character.toUpperCase(name.charAt(0)) + name.substring(1);
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            name = "N" + name;
        }
        if (name.length() == 1) {
            name = "R" + name;
        }
        return name;
    }

    /**
     * 字段名：按 '_' '.' '-' ' ' 分段驼峰化，首字母小写，非法字符丢弃。
     * {@code offer_id -> offerId, @type -> atType, 3d_model -> n3dModel}。
     */
    public static String toFieldName(String raw) {
        // 先用正则把原始名切成"字母数字段"，再驼峰拼接：offer_id -> offerId, postings_sku -> postingsSku
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("[A-Za-z0-9]+").matcher(raw);
        StringBuilder sb = new StringBuilder();
        int cursor = 0;
        while (matcher.find()) {
            String gap = raw.substring(cursor, matcher.start());
            cursor = matcher.end();
            if (sb.length() > 0 && !isSeparatorGap(gap)) {
                // 两个词之间夹着非分隔符的非法字符（a&b -> axB），用 x 标记，避免"ab"这种信息丢失
                sb.append('x');
            }
            // 第一段保持原大小写，后续段首字母大写：offer_id -> offerId
            sb.append(sb.length() == 0 ? matcher.group() : capitalize(matcher.group()));
        }
        // "@type" 这类：开头的非法字符被丢弃后，首段的 t 必须提成大写再补 x，得到 atType；
        // "3d_model" 这类数字开头的交给下面的 n 前缀，得到 n3dModel
        if (startsWithJunk(raw) && sb.length() > 0) {
            // '@' 读作 "at"：type -> Type，补上 t 得到 atType（@type 是 protobuf Any 的典型字段）
            String first = capitalize(sb.toString().substring(0, 1)) + sb.substring(1);
            sb.setLength(0);
            sb.append('a').append('t').append(first);
        }
        String name = sb.length() == 0 ? "value" : sb.toString();
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            name = "n" + name;
        }
        if (isJavaKeyword(name) || isObjectMember(name)) {
            name = name + "_";
        }
        return name;
    }

    private static boolean isSeparatorGap(String gap) {
        return gap.chars().allMatch(c -> c == '_' || c == '-' || c == ' ' || c == '.');
    }

    /** 首字符是非分隔符的非法字符（例如 {@code @type} 的 '@'）。 */
    private static boolean startsWithJunk(String raw) {
        if (raw.isEmpty()) {
            return false;
        }
        char first = raw.charAt(0);
        // 数字开头由下面的 n 前缀处理，这里只管 '@'、'$' 之外的符号
        return !Character.isLetterOrDigit(first) && first != '_' && first != '-' && first != ' '
                && first != '.' && first != '/';
    }

    /** 字段名转 getter/setter 后缀：offerId -> OfferId；foo_ -> Foo_ 这类保留合法。 */
    public static String toMethodSuffix(String fieldName) {
        return capitalize(fieldName);
    }

    /**
     * 常量名：只保留字母数字，'_' 分隔，特殊字符转下划线。
     * {@code UNKNOWN -> UNKNOWN, REVIEW_SCORE -> REVIEW_SCORE, '-' -> _}。
     */
    public static String toConstantName(String raw) {
        String name = raw.trim().replaceAll("[^A-Za-z0-9]+", "_");
        name = name.replaceAll("^_+|_+$", "");
        if (name.isEmpty()) {
            name = "EMPTY";
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            name = "N" + name;
        }
        if (isJavaKeyword(name)) {
            name = name + "_";
        }
        return name;
    }

    /**
     * 类名冲突时使用的别名，带原名前缀以保证稳定可复现。
     * {@code modelOf("money.Money") -> modelOfMoney}。前缀超长时截断并把长度写进名字，避免再次冲突。
     */
    public static String aliasedName(String raw) {
        String rawPrefix = raw.replaceAll("[^A-Za-z0-9._]+", "");
        String prefix = rawPrefix.length() > ALIAS_PREFIX_MAX
                ? rawPrefix.substring(0, ALIAS_PREFIX_MAX) + "_" + rawPrefix.length()
                : rawPrefix;
        String alias = toClassName(prefix) + toClassName(raw);
        return alias.length() > 120 ? alias.substring(0, 120) : alias;
    }

    /** 首字母大写，其余保持。 */
    public static String capitalize(String s) {
        if (s.isEmpty()) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    /** 首字母小写，其余保持。 */
    public static String decapitalize(String s) {
        if (s.isEmpty()) {
            return s;
        }
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }

    /**
     * 是否适合"单词按空格分词"的判断：按 camelCase 拆分后每个词都很小写的驼峰标识，
     * 例如 {@code DeliveryFBS -> [Delivery, FBS], FBO -> [FBO], Fbs -> [Fbs]}。
     */
    public static List<String> splitCamelWords(String s) {
        List<String> words = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return words;
        }
        StringBuilder current = new StringBuilder();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (!Character.isLetterOrDigit(c)) {
                if (current.length() > 0) {
                    words.add(current.toString());
                    current.setLength(0);
                }
                continue;
            }
            if (current.length() > 0) {
                char last = current.charAt(current.length() - 1);
                char next = i + 1 < chars.length ? chars[i + 1] : 0;
                boolean boundary =
                        // 小写/数字 -> 大写：DeliveryFBS 在 y|F 断开
                        ((Character.isLowerCase(last) || Character.isDigit(last)) && Character.isUpperCase(c))
                        // 连续大写后接大写+小写：FBSWarehouse 在 S|W 断开
                        || (Character.isUpperCase(last) && Character.isUpperCase(c)
                            && next != 0 && Character.isLowerCase(next));
                if (boundary) {
                    words.add(current.toString());
                    current.setLength(0);
                }
            }
            current.append(c);
        }
        if (current.length() > 0) {
            words.add(current.toString());
        }
        return words;
    }


    /** 是否是全大写缩写词（例如 FBX / FBS / API）。 */
    public static boolean isAcronym(String word) {
        return word.length() > 1 && word.chars().allMatch(c -> Character.isUpperCase(c) || Character.isDigit(c));
    }

    /**
     * 去掉非法字符但保持大小写，不做驼峰化。
     * 例如 {@code @type -> type, Prices&StocksAPI -> PricesStocksAPI, QuestionAPI_Get -> QuestionAPIGet}。
     */
    public static String identifier(String raw) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                continue;
            }
            if (sb.length() == 0) {
                if (Character.isJavaIdentifierStart(c)) {
                    sb.append(c);
                } else {
                    // 数字开头：加 n 前缀保证是合法标识符起点
                    sb.append('n').append(c);
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /** 稳定的去重名字：base 已占用则 base2、base3 ... */
    public static String uniqueName(String base, Set<String> taken) {
        if (!taken.contains(base)) {
            return base;
        }
        int i = 2;
        while (taken.contains(base + i)) {
            i++;
        }
        return base + i;
    }

    /** 便于测试/调试：去重并保序。 */
    public static List<String> dedupe(List<String> in) {
        return new ArrayList<>(new LinkedHashSet<>(in));
    }
}
