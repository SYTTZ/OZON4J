package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 经济价格的商品.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FilterWithQuant {

    /**
     * 经济商品的活跃性.
     */
    @JsonProperty("created")
    private Boolean created;

    /**
     * 经济商品,在所有地位.
     */
    @JsonProperty("exists")
    private Boolean exists;
}
