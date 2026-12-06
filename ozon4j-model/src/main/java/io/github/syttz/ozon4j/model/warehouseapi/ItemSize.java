package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的质量.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemSize {

    /**
     * 货物高度为毫米.
     */
    @JsonProperty("height_mm")
    private Integer heightMm;

    /**
     * 货物长度为毫米.
     */
    @JsonProperty("length_mm")
    private Integer lengthMm;

    /**
     * 货物纬度为毫米.
     */
    @JsonProperty("width_mm")
    private Integer widthMm;
}
