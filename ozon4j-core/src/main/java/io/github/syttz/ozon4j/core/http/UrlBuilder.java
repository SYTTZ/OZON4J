package io.github.syttz.ozon4j.core.http;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;

/**
 * URL 路径与查询串拼接工具。由生成的 client 使用（Performance API 的 query 参数）。
 *
 * <p>示例：</p>
 * <pre>
 * UrlBuilder.query("/api/client/campaign/" + UrlBuilder.encode(campaignId),
 *         "page", page, "pageSize", pageSize);
 * // → /api/client/campaign/123?page=1&amp;pageSize=20
 * </pre>
 *
 * <p>规则：</p>
 * <ul>
 *   <li>值为 null → 该参数不出现在查询串</li>
 *   <li>集合 → 每个元素一个同名参数（{@code ?ids=1&ids=2}），与 Ozon 文档的 explode 语义一致</li>
 *   <li>字符串统一 UTF-8 urlencode；路径段里的 {@code /} 也编码，避免参数注入</li>
 * </ul>
 */
public final class UrlBuilder {

    private UrlBuilder() {
    }

    /** 对单个 path 参数做 URL 编码。null 编码为空串。 */
    public static String encode(Object value) {
        return value == null ? "" : URLEncoder.encode(String.valueOf(value), StandardCharsets.UTF_8)
                .replace("+", "%20");
    }

    /** 只有路径参数、没有查询串。 */
    public static String path(String path) {
        return path;
    }

    /**
     * 拼接查询串。{@code nameValuePairs} 必须是偶数长度：name1, value1, name2, value2 ...
     *
     * @throws IllegalArgumentException 参数个数为奇数
     */
    public static String query(String path, Object... nameValuePairs) {
        if (nameValuePairs.length == 0) {
            return path;
        }
        if (nameValuePairs.length % 2 != 0) {
            throw new IllegalArgumentException("name/value 必须成对");
        }
        StringBuilder sb = new StringBuilder(path);
        char sep = path.indexOf('?') >= 0 ? '&' : '?';
        for (int i = 0; i < nameValuePairs.length; i += 2) {
            String name = String.valueOf(nameValuePairs[i]);
            Object value = nameValuePairs[i + 1];
            if (value == null) {
                continue;
            }
            if (value instanceof Collection<?> c) {
                for (Object v : c) {
                    if (v == null) {
                        continue;
                    }
                    sb.append(sep).append(name).append('=').append(encode(v));
                    sep = '&';
                }
            } else {
                sb.append(sep).append(name).append('=').append(encode(value));
                sep = '&';
            }
        }
        return sb.toString();
    }
}
