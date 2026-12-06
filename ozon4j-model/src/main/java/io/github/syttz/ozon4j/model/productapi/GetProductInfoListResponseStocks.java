package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于剩余商品的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseStocks {

    /**
     * 如果现在,我们有剩余的东西.，则为 {@code true}
     */
    @JsonProperty("has_stock")
    private Boolean hasStock;

    /**
     * 剩余货物状况.
     */
    @JsonProperty("stocks")
    private List<GetProductInfoListResponseStocksStock> stocks;
}
