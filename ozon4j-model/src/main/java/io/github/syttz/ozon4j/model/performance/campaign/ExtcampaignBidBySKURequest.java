package io.github.syttz.ozon4j.model.performance.campaign;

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
public class ExtcampaignBidBySKURequest {

    @JsonProperty("marketplaceId")
    private CamptypeMarketplaceID marketplaceId;

    @JsonProperty("paymentType")
    private CamptypeCampaignTypeRate paymentType;

    /**
     * Идентификатор товара: Ozon ID или SKU.
     */
    @JsonProperty("sku")
    private List<Long> sku;
}
