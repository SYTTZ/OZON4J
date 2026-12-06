package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收回货物的佣金.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv1PostingFbpListResponsePostingsFinancialDataProductsReturnCommission {

    /**
     * 金额.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 现在我们还要付钱.
     */
    @JsonProperty("payout")
    private Double payout;

    /**
     * 百分比的佣金.
     */
    @JsonProperty("percent")
    private Double percent;
}
