package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsListResponse {

    /**
     * 股票的清单.
     */
    @JsonProperty("actions")
    private List<SellerActionsListResponseAction> actions;

    /**
     * 股票总数.
     */
    @JsonProperty("total")
    private Long total;
}
