package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseCommission {

    /**
     * 运输费用.
     */
    @JsonProperty("delivery_amount")
    private Double deliveryAmount;

    /**
     * 百分比的佣金.
     */
    @JsonProperty("percent")
    private Double percent;

    /**
     * 返回的价格.
     */
    @JsonProperty("return_amount")
    private Double returnAmount;

    /**
     * 销售模式.
     */
    @JsonProperty("sale_schema")
    private String saleSchema;

    /**
     * 佣金是多少?
     */
    @JsonProperty("value")
    private Double value;
}
