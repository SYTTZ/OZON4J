package io.github.syttz.ozon4j.generator.render;

import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.util.Names;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 把俄文 description 渲染成安全、可读的 Javadoc。
 *
 * <p>原始描述里的 {@code <aside>}、{@code <a href>}、{@code <br>}、{@code @param}、
 * {@code <link>} 等内容如果直接写进注释，轻则生成乱码，重则让 javadoc 报错，所以统一转义，
 * 同时把常见的 markdown 写法（{@code **粗体**}、{@code `code`}）转成 Javadoc 标签。</p>
 */
public final class Javadocs {

    /** 连续 3 个以上换行折叠成 1 个空行。 */
    private static final Pattern BLANK_LINES = Pattern.compile("\\n{3,}");

    private Javadocs() {
    }

    /**
     * 生成 Javadoc 块，带缩进。
     *
     * @param summary     首行摘要（通常是字段/类描述）
     * @param extraLines  追加在空白行之后的内容，会整体转义
     */
    public static void append(StringBuilder sb, String indent, String summary, List<String> extraLines) {
        List<String> lines = new ArrayList<>();
        // 以 @ 开头的行是块标签（如 @deprecated），必须紧贴 Javadoc 结尾，不能与正文间插空行
        List<String> blockTags = new ArrayList<>();
        if (summary != null && !summary.isBlank()) {
            lines.add(oneLine(summary));
        }
        if (extraLines != null) {
            for (String extra : extraLines) {
                if (extra != null && !extra.isBlank()) {
                    String text = escapeText(extra.replace("\r\n", "\n").replace("\r", "\n"));
                    if (text.stripLeading().startsWith("@")) {
                        blockTags.add(text);
                    } else {
                        // 这里只做 HTML 转义；`(`) 等 markdown 在 extra 里保持原样，避免把注释写得太花
                        lines.add(text);
                    }
                }
            }
        }
        if (lines.isEmpty()) {
            return;
        }
        if (lines.isEmpty() && blockTags.isEmpty()) {
            return;
        }
        sb.append(indent).append("/**\n");
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                sb.append(indent).append(" *\n");
            }
            for (String line : lines.get(i).split("\\n", -1)) {
                sb.append(indent).append(" * ").append(line.isBlank() ? "" : line.stripTrailing()).append('\n');
            }
        }
        for (String tag : blockTags) {
            if (!lines.isEmpty()) {
                sb.append(indent).append(" *\n");
            }
            boolean first = true;
            for (String line : tag.split("\\n", -1)) {
                sb.append(indent).append(" * ").append(line.stripTrailing()).append('\n');
                first = false;
            }
        }
        sb.append(indent).append(" */\n");
    }

    /** 字段注释的附加信息：长度/范围/示例/是否必填。必填字段不再啰嗦地写"必填"。 */
    public static List<String> fieldExtras(RawSchema schema, boolean required, String defaultValue) {
        List<String> extras = new ArrayList<>();
        if (schema.minLength != null && schema.minLength > 0) {
            extras.add("长度：至少 " + schema.minLength + " 个字符。");
        }
        if (schema.maxLength != null && schema.maxLength > 0 && schema.maxLength < 1_000_000) {
            extras.add("长度：最多 " + schema.maxLength + " 个字符。");
        }
        if (schema.minimum != null || schema.maximum != null) {
            StringBuilder range = new StringBuilder("取值范围：");
            if (schema.minimum != null) {
                range.append("最小值 ").append(trimNumber(schema.minimum));
            }
            if (schema.maximum != null) {
                range.append(schema.minimum != null ? "，" : "").append("最大值 ").append(trimNumber(schema.maximum));
            }
            extras.add(range.append('。').toString());
        }
        if (schema.pattern != null && !schema.pattern.isBlank()) {
            extras.add("格式：" + schema.pattern);
        }
        if (defaultValue != null && !defaultValue.isBlank()) {
            extras.add("默认值：" + defaultValue);
        }
        if (schema.deprecated) {
            extras.add("已废弃");
        }
        if (schema.readOnly) {
            extras.add("只读（仅响应返回）");
        }
        if (schema.writeOnly) {
            extras.add("只写（仅请求传入）");
        }
        // 时间字段最容易用错：补上格式、时区约定与构造示例
        extras.addAll(dateTimeHint(schema));
        return extras;
    }

    /** 时间字段的用法提示；非时间字段返回空列表（多行，便于阅读）。 */
    static List<String> dateTimeHint(RawSchema schema) {
        String format = schema.format == null ? "" : schema.format.trim().toLowerCase(java.util.Locale.ROOT);
        if (!"string".equals(schema.normalizedType())) {
            return List.of();
        }
        // 纯日期：只要年-月-日
        if ("date".equals(format) || "yyyy-mm-dd".equals(format)) {
            return List.of(
                    "日期格式：{@code yyyy-MM-dd}，例如 {@code 2026-01-15}。",
                    "构造：{@code LocalDate.of(2026, 1, 15)} 或 {@code LocalDate.parse(\"2026-01-15\")}");
        }
        if (!"date-time".equals(format)) {
            return List.of();
        }
        if (schema.readOnly) {
            return List.of(
                    "时间格式：ISO 8601 UTC，形如 {@code 2026-01-15T10:00:00Z}。",
                    "转为本地时间：{@code value.atZoneSameInstant(ZoneId.of(\"Asia/Shanghai\"))}。");
        }
        return List.of(
                "时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。",
                "直接构造：{@code OffsetDateTime.parse(\"2026-01-15T10:00:00Z\")}",
                "北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8))"
                        + ".withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。");
    }

    /**
     * 单行摘要：转义 HTML + markdown 转 Javadoc 标签。
     *
     * <p>Ozon 文档里大量描述是"标题行 + '：' + 列表"，对字段来说超长且重复，
     * 这里对"包含列表的多段描述"只保留第一句并加"见文档"，详见 {@link #summarize}。</p>
     */
    static String oneLine(String text) {
        String escaped = escapeText(text.replace("\r\n", "\n").replace("\r", "\n"));
        // `code` -> {@code code}；**bold** -> <b>bold</b>
        escaped = escaped.replaceAll("`([^`\\n]+)`", "{@code $1}");
        escaped = escaped.replaceAll("\\*\\*([^*\\n]+)\\*\\*", "<b>$1</b>");
        escaped = BLANK_LINES.matcher(escaped).replaceAll("\n\n");
        return escaped.strip();
    }

    /**
     * 用来做 Javadoc 首行的摘要：多行且首行以"："结尾（俄文文档的"标题：列表"写法）时，
     * 取首行并去掉末尾冒号，否则取首行原文。
     */
    public static String summarize(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        String oneLine = oneLine(text);
        int nl = oneLine.indexOf('\n');
        String first = nl < 0 ? oneLine : oneLine.substring(0, nl);
        first = first.strip();
        // 首行是纯 HTML（例如 "&lt;br&gt;"）时没有信息量：跳过 HTML 行，取第一个有内容的行
        if (isPureHtml(first)) {
            first = oneLine.lines().map(String::strip).filter(l -> !l.isBlank() && !isPureHtml(l))
                    .findFirst().orElse("");
        }
        while (first.endsWith("：") || first.endsWith(":")) {
            first = first.substring(0, first.length() - 1).strip();
        }
        return first.isBlank() ? null : first;
    }

    private static boolean isPureHtml(String line) {
        return line.replaceAll("&lt;[^&]*&gt;", "").replaceAll("<[^>]*>", "").isBlank();
    }

    /** 转义 HTML 特殊字符，避免生成非法 Javadoc。 */
    public static String escapeText(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    /** 生成"必须至少提供其中一个字段"的提示，用于 oneOf。 */
    public static String oneOfHint(RawSchema schema) {
        if (schema.oneOfRequired.isEmpty()) {
            return null;
        }
        List<String> groups = new ArrayList<>();
        for (List<String> required : schema.oneOfRequired) {
            List<String> names = new ArrayList<>();
            for (String field : required) {
                names.add("`" + field + "`");
            }
            groups.add(String.join(" + ", names));
        }
        return "以下字段组至少提供一组：" + String.join("；", groups) + "。";
    }

    /** 生成枚举常量名，保证类内唯一且合法。 */
    public static List<String> enumConstantNames(RawSchema schema, Set<String> taken) {
        Set<String> used = new LinkedHashSet<>(taken);
        List<String> names = new ArrayList<>();
        for (RawSchema.EnumValue value : schema.enumValues) {
            // 常量名保持文档原样（包括小写），代码可读性最高；只有值不是合法标识符时才转换
            String base = value.identifierSafe ? value.text : Names.toConstantName(value.text);
            String name = Names.uniqueName(base, used);
            used.add(name);
            names.add(name);
        }
        return names;
    }

    /** 常量名与枚举类自身成员（value/getValue/fromValue/values/valueOf）撞名时保留这些名字。 */
    public static Set<String> enumReservedNames() {
        return Set.of("value", "getValue", "fromValue", "values", "valueOf");
    }

    private static String trimNumber(double d) {
        if (d == Math.rint(d) && !Double.isInfinite(d)) {
            return String.valueOf((long) d);
        }
        return String.valueOf(d);
    }
}
