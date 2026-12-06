package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfo {

    /**
     * 销售模式: - {@code FBO}, - {@code FBS}.
     */
    @JsonProperty("delivery_schemas")
    private List<Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfoDeliverySchemaEnum> deliverySchemas;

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
}
