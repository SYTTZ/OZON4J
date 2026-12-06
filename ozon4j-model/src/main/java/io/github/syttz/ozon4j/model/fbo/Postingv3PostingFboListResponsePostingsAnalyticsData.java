package io.github.syttz.ozon4j.model.fbo;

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
public class Postingv3PostingFboListResponsePostingsAnalyticsData {

    /**
     * 只有卖家可以从中出售.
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
     * 付款方式: - {@code  网上 }; - {@code  } 银行Ozon 卡{@code ; - } 发行时自动注册 Ozon 银行卡{@code ; - } 收到时保存的卡{@code ; - } 快速支付系统{@code ; - } Ozon 发行 {@code ; - } 支付账户{@code ; - }SberPay{@code ; - } 外卖家的前付`.
     */
    @JsonProperty("payment_type_group_name")
    private String paymentTypeGroupName;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 订单发送仓库的名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
