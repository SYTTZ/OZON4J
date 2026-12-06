package io.github.syttz.ozon4j.model.fbsr;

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
public class FbsPostingShipV4ResponseShipAdditionalData {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<Fbsv4PostingProductDetailWithoutDimensions> products;
}
