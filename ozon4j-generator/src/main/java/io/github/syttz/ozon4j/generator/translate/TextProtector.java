package io.github.syttz.ozon4j.generator.translate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 翻译前的文本保护：把不该被翻译的片段替换成占位符，翻译后原样还原。
 *
 * <p>需要保护的片段：</p>
 * <ul>
 *   <li>HTML 标签：{@code <aside class="warning">}、{@code <br>}、{@code </p>}</li>
 *   <li>Markdown 行内代码：{@code `offer_id`}</li>
 *   <li>URL：{@code https://seller-edu.ozon.ru/...}</li>
 *   <li>模板变量：{@code {id}}</li>
 * </ul>
 *
 * <p>占位符形如 {@code ZZX100XZZ}：实测 NLLB 对 {@code ⟦0⟧} 这类纯符号容易丢弃，
 * 对"字母数字词"形式的标记保留率更高。</p>
 */
public final class TextProtector {

    /** 按优先级保护：先 HTML 标签，再行内代码，再 URL，最后模板变量。 */
    private static final List<Pattern> PATTERNS = List.of(
            Pattern.compile("<[^>]+>"),
            Pattern.compile("`[^`\\n]+`"),
            Pattern.compile("https?://\\S+"),
            Pattern.compile("\\{[^{}\\n]{1,50}}")
    );

    // 用独特的字母数字标记：模型对 ⟦0⟧ 这类符号容易丢弃，对 ZZXn 这种"词"保留率更高
    /** 西里尔字母：用于判断"反引号里是代码还是俄文说明"。 */
    private static final Pattern CYRILLIC = Pattern.compile("[А-Яа-яЁё]");

    private static final String OPEN = "ZZX";
    private static final String CLOSE = "XZZ";

    private TextProtector() {
    }

    /** 保护后的文本 + 还原所需的映射。 */
    public record Protected(String text, Map<String, String> placeholders) {
    }

    /** 把受保护的片段替换成占位符。 */
    public static Protected protect(String input) {
        String text = input;
        Map<String, String> placeholders = new LinkedHashMap<>();
        for (Pattern pattern : PATTERNS) {
            Matcher matcher = pattern.matcher(text);
            StringBuilder sb = new StringBuilder();
            while (matcher.find()) {
                String segment = matcher.group();
                // 反引号里也可能是俄文说明（如 `Продавец`、`картой онлайн`），
                // 这种要翻译，不能当代码保护起来。判据：含西里尔字母即视为自然语言。
                if (segment.startsWith("`") && CYRILLIC.matcher(segment).find()) {
                    matcher.appendReplacement(sb, Matcher.quoteReplacement(segment));
                    continue;
                }
                String placeholder = OPEN + (placeholders.size() + 100) + CLOSE;
                placeholders.put(placeholder, segment);
                matcher.appendReplacement(sb, Matcher.quoteReplacement(placeholder));
            }
            matcher.appendTail(sb);
            text = sb.toString();
        }
        return new Protected(text, placeholders);
    }

    /** 把占位符还原成原文；模型若弄丢了某个占位符，尽量保留原样而不报错。 */
    public static String restore(String translated, Map<String, String> placeholders) {
        String result = translated == null ? "" : translated;
        // 占位符可能嵌套（后一步的保护片段落在前一步的占位符内部），
        // 例如 `url ⟦1⟧` 处还原出 "⟦0⟧⟦1⟧"，所以循环还原直到不再变化
        boolean changed = true;
        for (int guard = 0; changed && guard < 10; guard++) {
            changed = false;
            for (var entry : placeholders.entrySet()) {
                if (result.contains(entry.getKey())) {
                    result = result.replace(entry.getKey(), entry.getValue());
                    changed = true;
                }
            }
        }
        // 仍残留的占位符说明模型破坏了结构，原样丢弃占位符而不是替换成乱码
        result = result.replaceAll("[\u27E6-\u27E7]\\d+[\u27E6-\u27E7]", "");
        return result;
    }

    /** 是否含有可保护片段（用于测试与诊断）。 */
    public static boolean hasProtectedContent(String text) {
        for (Pattern pattern : PATTERNS) {
            if (pattern.matcher(text).find()) {
                return true;
            }
        }
        return false;
    }

    /** 把长文本切成段落（按空行），避免单段过长导致模型截断。 */
    public static List<String> paragraphs(String text) {
        List<String> result = new ArrayList<>();
        for (String block : text.split("\\n{2,}")) {
            if (!block.isBlank()) {
                result.add(block);
            }
        }
        return result;
    }
}
