package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的尺寸.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3Dimensions {

    /**
     * 包装的高度.
     */
    @JsonProperty("height")
    private String height;

    /**
     * 商品的长度.
     */
    @JsonProperty("length")
    private String length;

    /**
     * 货物重量在包装中.
     */
    @JsonProperty("weight")
    private String weight;

    /**
     * 包装的纬度.
     */
    @JsonProperty("width")
    private String width;
}
