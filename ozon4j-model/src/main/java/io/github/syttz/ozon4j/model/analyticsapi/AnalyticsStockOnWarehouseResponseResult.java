package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalyticsStockOnWarehouseResponseResult {

    /**
     * 商品和残品信息.
     */
    @JsonProperty("rows")
    private List<AnalyticsStockOnWarehouseResultRows> rows;
}
