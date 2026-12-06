package io.github.syttz.ozon4j.model.digital;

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
public class PostingPostingAnalyticsData {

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
     * 标志着获取者是法人: - {@code true} 法人, - {@code false} 个人.
     */
    @JsonProperty("is_legal")
    private Boolean isLegal;

    /**
     * 拥有Premium订阅.
     */
    @JsonProperty("is_premium")
    private Boolean isPremium;

    /**
     * 付款方式: - {@code картой онлайн}, - {@code карта Ozon Банка}, - {@code автосписание с карты Ozon Банка при выдаче}, - {@code сохранённой картой при получении}, - {@code Система Быстрых Платежей}, - {@code Ozon Рассрочка}, - {@code оплата на расчётный счёт}, - {@code SberPay}.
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
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
