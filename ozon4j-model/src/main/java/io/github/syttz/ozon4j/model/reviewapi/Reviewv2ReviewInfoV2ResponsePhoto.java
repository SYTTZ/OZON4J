package io.github.syttz.ozon4j.model.reviewapi;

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
public class Reviewv2ReviewInfoV2ResponsePhoto {

    /**
     * 它们是高的.
     */
    @JsonProperty("height")
    private Integer height;

    /**
     * 照片的链接.
     */
    @JsonProperty("url")
    private String url;

    /**
     * 纬度.
     */
    @JsonProperty("width")
    private Integer width;
}
