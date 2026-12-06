package io.github.syttz.ozon4j.model.categoryapi;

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
public class V1GetProductPlacementZoneInfoResponse {

    /**
     * 商品的列表,包括其位置.
     */
    @JsonProperty("products_placement")
    private List<GetProductPlacementZoneInfoResponseProductPlacement> productsPlacement;
}
