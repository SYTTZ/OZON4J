package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class Analyticsv1AnalyticsLocalSaleTotalResponseOverpaymentItem {

    /**
     * 销售模式: - {@code FBO}, - {@code FBS}.
     */
    @JsonProperty("delivery_schema")
    private List<Analyticsv1AnalyticsLocalSaleTotalResponseOverpaymentItemDeliverySchemaEnum> deliverySchema;

    /**
     * 引用商品的图像.
     */
    @JsonProperty("image")
    private String image;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 总额代价.
     */
    @JsonProperty("total_overpayment")
    private Double totalOverpayment;
}
