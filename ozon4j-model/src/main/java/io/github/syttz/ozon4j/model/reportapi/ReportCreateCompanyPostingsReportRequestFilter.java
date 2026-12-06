package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportCreateCompanyPostingsReportRequestFilter {

    /**
     * 取消的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private List<Long> cancelReasonId;

    /**
     * 工作模式  FBO或 FBS. 对于一个请求,只能输送一个值: * {@code fbo}  为了获得 FBO 模式的报表, * {@code fbs} 为了获得 FBS 模式的报表.
     */
    @JsonProperty("delivery_schema")
    private List<String> deliverySchema;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 订单的处理时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("processed_at_from")
    private OffsetDateTime processedAtFrom;

    /**
     * 订单在个人办公室出现的时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("processed_at_to")
    private OffsetDateTime processedAtTo;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private List<Long> sku;

    /**
     * 文件的内容.
     */
    @JsonProperty("status_alias")
    private List<String> statusAlias;

    /**
     * 数字状态.
     */
    @JsonProperty("statuses")
    private List<Long> statuses;

    /**
     * 商品名称.
     */
    @JsonProperty("title")
    private String title;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private List<Long> warehouseId;

    /**
     * 输送方式标识符. 通过 [/v1/delivery-method/list]
     */
    @JsonProperty("delivery_method_id")
    private List<Long> deliveryMethodId;

    /**
     * 快速送货: - {@code true} 只送到Ozon Express; - {@code false} 只送到没有Ozon Express. 如果没有送到,所有货物都会返回.
     */
    @JsonProperty("is_express")
    private Boolean isExpress;
}
