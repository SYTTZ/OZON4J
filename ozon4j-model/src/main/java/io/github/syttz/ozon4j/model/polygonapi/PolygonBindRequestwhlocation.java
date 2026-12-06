package io.github.syttz.ozon4j.model.polygonapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 仓库的位置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PolygonBindRequestwhlocation {

    /**
     * 仓库的地理广度.
     */
    @JsonProperty("lat")
    private String lat;

    /**
     * 仓库的地理位置长度.
     */
    @JsonProperty("lon")
    private String lon;
}
