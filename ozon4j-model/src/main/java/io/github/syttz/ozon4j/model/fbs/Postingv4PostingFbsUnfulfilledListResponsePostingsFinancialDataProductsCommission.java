package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的佣金.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialDataProductsCommission {

    /**
     * 商品佣金的规模.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 汇率代码是该委员会使用的.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 百分比的佣金.
     */
    @JsonProperty("percent")
    private Long percent;
}
