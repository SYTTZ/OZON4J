package io.github.syttz.ozon4j.model.performance.product;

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
public class ExtcampaignGetProductsCompetitiveBidsResponse {

    /**
     * Список ставок.
     */
    @JsonProperty("bids")
    private List<GetProductsCompetitiveBidsResponseBids> bids;

    /**
     * Идентификатор кампании.
     */
    @JsonProperty("campaignId")
    private String campaignId;
}
