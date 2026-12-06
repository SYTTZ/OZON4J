package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseStocksStock {

    /**
     * 现在在仓库里.
     */
    @JsonProperty("present")
    private Integer present;

    /**
     * 预定了.
     */
    @JsonProperty("reserved")
    private Integer reserved;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 销售模式.
     */
    @JsonProperty("source")
    private String source;
}
