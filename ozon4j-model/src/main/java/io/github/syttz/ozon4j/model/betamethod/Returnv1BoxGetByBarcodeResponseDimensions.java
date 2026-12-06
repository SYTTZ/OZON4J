package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 盒子的格拉比特是厘米.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Returnv1BoxGetByBarcodeResponseDimensions {

    /**
     * 它们是高的.
     */
    @JsonProperty("height")
    private Integer height;

    /**
     * 长时间.
     */
    @JsonProperty("length")
    private Integer length;

    /**
     * 纬度.
     */
    @JsonProperty("width")
    private Integer width;
}
