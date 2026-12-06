package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分析数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsAnalyticsData {

    /**
     * 只有 rFBS 运输和来自东盟的销售人员.
     */
    @JsonProperty("city")
    private String city;

    /**
     * 发货时间和开始日期. 只有通过 [Ozon 发货]#tag/OzonLogistics 发货.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("client_delivery_date_begin")
    private OffsetDateTime clientDeliveryDateBegin;

    /**
     * 预期到期的日期,只需通过 [Ozon 交货]#tag/OzonLogistics 发送.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("client_delivery_date_end")
    private OffsetDateTime clientDeliveryDateEnd;

    /**
     * 交货开始日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("delivery_date_begin")
    private OffsetDateTime deliveryDateBegin;

    /**
     * 交货结束日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("delivery_date_end")
    private OffsetDateTime deliveryDateEnd;

    /**
     * 运输方式.
     */
    @JsonProperty("delivery_type")
    private String deliveryType;

    /**
     * 如果收件人法人，则为 {@code true}
     */
    @JsonProperty("is_legal")
    private Boolean isLegal;

    /**
     * 如果收件人有Premium订阅，则为 {@code true}
     */
    @JsonProperty("is_premium")
    private Boolean isPremium;

    /**
     * 付款方式: - {@code картой онлайн}; - {@code карта Ozon Банка}; - {@code автосписание с карты Ozon Банка при выдаче}; - {@code сохранённой картой при получении}; - {@code Система Быстрых Платежей}; - {@code Ozon Рассрочка}; - {@code оплата на расчётный счёт}; - {@code SberPay}; - {@code предоплата на стороне внешнего продавца}.
     */
    @JsonProperty("payment_type_group_name")
    private String paymentTypeGroupName;

    /**
     * 只有 rFBS 发送.
     */
    @JsonProperty("region")
    private String region;

    /**
     * 交货服务.
     */
    @JsonProperty("tpl_provider")
    private String tplProvider;

    /**
     * 交货服务的标识符.
     */
    @JsonProperty("tpl_provider_id")
    private Long tplProviderId;

    /**
     * 订单发送仓库的名称.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
