package io.github.syttz.ozon4j.model.pricesstocks;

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
public class Productsv1GetProductInfoStocksByWarehouseFbsResponse {

    /**
     * 这是一种方法的结果.
     */
    @JsonProperty("result")
    private List<Productsv1GetProductInfoStocksByWarehouseFbsResponseResult> result;
}
