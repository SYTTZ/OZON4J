package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 详细说明退款金额.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetFinanceBalanceV1ResponseReturnsDetails {

    @JsonProperty("partner_programs")
    private V1GetFinanceBalanceV1ResponsePartnerMoney partnerPrograms;

    /**
     * 分,可以得到.
     */
    @JsonProperty("points_for_discounts")
    private String pointsForDiscounts;

    @JsonProperty("revenue")
    private V1GetFinanceBalanceV1ResponseRevenueMoney revenue;
}
