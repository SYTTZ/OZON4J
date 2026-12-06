package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class Postingv2PostingDigitalListResponsePostingsAnalyticsData {

    /**
     * 只有 rFBS 运输和来自东盟的销售人员.
     */
    @JsonProperty("city")
    private String city;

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
     * 只有 rFBS 发送.
     */
    @JsonProperty("region")
    private String region;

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
