package io.github.syttz.ozon4j.model.betamethod;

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
public class Productv1ProductMismatchesListResponseResult {

    /**
     * 如果商品的特征有不一致，则为 {@code true}
     */
    @JsonProperty("has_mismatches")
    private Boolean hasMismatches;

    /**
     * 没有什么不同.
     */
    @JsonProperty("mismatches")
    private List<Productv1ProductMismatchesListResponseResultMismatches> mismatches;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
