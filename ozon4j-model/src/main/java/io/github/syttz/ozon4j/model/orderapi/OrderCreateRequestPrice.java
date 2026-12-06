package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreateRequestPrice {

    /**
     * 货币代码.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 价值的部分是钱.
     */
    @JsonProperty("nanos")
    private Integer nanos;

    /**
     * 部分价格是卢布.
     */
    @JsonProperty("units")
    private Long units;
}
