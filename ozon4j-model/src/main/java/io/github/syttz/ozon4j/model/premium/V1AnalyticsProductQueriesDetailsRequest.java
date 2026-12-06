package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AnalyticsProductQueriesDetailsRequest {

    /**
     * 分析开始形成的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_from")
    private OffsetDateTime dateFrom;

    /**
     * 分析的形成结束日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_to")
    private OffsetDateTime dateTo;

    /**
     * 要求的限量为一个 SKU. 最多是15个请求.
     */
    @JsonProperty("limit_by_sku")
    private Integer limitBySku;

    /**
     * 返回请求的页面号码.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的元素数量.
     */
    @JsonProperty("page_size")
    private Integer pageSize;

    /**
     * 产品标识符的 SKU 列表, Ozon 系统中的产品标识符.
     */
    @JsonProperty("skus")
    private List<Long> skus;

    @JsonProperty("sort_by")
    private V1AnalyticsProductQueriesDetailsRequestSortBy sortBy;

    @JsonProperty("sort_dir")
    private V1AnalyticsProductQueriesDetailsRequestSortDir sortDir;
}
