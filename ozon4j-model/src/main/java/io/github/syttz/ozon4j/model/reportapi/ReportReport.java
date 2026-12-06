package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 报表的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportReport {

    /**
     * 其他参数.
     */
    @JsonProperty("additional_data")
    private List<ReportcommonReportAdditionalDataItem> additionalData;

    /**
     * 报表的唯一标识符. 为了获得报表,请将这个值输入到 [/v1/report/info]#operation/ReportAPI_ReportInfo.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 报表的创建日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 报表生成时的错误代码.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 报表的时间和日期,如果报表在2025年10月14日之前已形成,则该字段将返回空白.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    /**
     * 链接到XLSX文件. 链接可在查询完成5分钟后供货单{@code SELLER_RETURNS}类型的报表.
     */
    @JsonProperty("file")
    private String file;

    /**
     * 经销商创建报表时所指出的过器.
     */
    @JsonProperty("params")
    private Map<String, Object> params;

    /**
     * 报表类型: - {@code SELLER_PRODUCTS}  关于商品的报表; - {@code SELLER_STOCK}  关于商品剩余的报表; - {@code SELLER_RETURNS}  关于回报的报表; - {@code SELLER_POSTINGS}  关于发货的报表; - {@code SELLER_DISCOUNTED}  关于价值观的商品的报表; - {@code MUTUAL_SETTLEMENT}  关于相互账单的报表; - {@code DOCUMENT_B2B_SALES}  关于对法人销售的报表; - {@code COMPENSATION_REPORT}  关于赔偿的报表; - {@code DECOMPENSATION_REPORT}  关于退偿的报表; - {@code MARKED_PRODUCTS_SALES} 标记的商品销售报表; - {@code SELLER_PLACEMENT_BY_PRODUCTS} 关于商品的销售价值的报表; - {@code SELLER_PLACEMENT_BY_SUPPLIES} 关于供应的销售价值的报表; - {@code FINANCE_REALIZATION_NUMBER} 关于商品的销售报表; - {@code FINANCE_REALIZATION_NUMBER_POSTING} 关于商品的销售后的报表.
     */
    @JsonProperty("report_type")
    private String reportType;

    /**
     * 报表生成状态: - {@code waiting} 在处理的排队中, - {@code processing} 正在处理, - {@code success} 报表成功创建, - {@code failed} 报表创建时出现错误.
     */
    @JsonProperty("status")
    private String status;
}
