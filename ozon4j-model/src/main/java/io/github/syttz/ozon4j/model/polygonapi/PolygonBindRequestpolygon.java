package io.github.syttz.ozon4j.model.polygonapi;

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
public class PolygonBindRequestpolygon {

    /**
     * 标识别站点.
     */
    @JsonProperty("polygon_id")
    private Long polygonId;

    /**
     * 在这个场地,货物的分钟时间.
     */
    @JsonProperty("time")
    private Long time;
}
