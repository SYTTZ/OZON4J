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
public class PolygonListResponsePolygon {

    /**
     * 交货场的坐标是{@code [[[lat,long],[lat,long]]]}格式.
     */
    @JsonProperty("coordinates")
    private String coordinates;

    /**
     * 标识别站点.
     */
    @JsonProperty("polygon_id")
    private Long polygonId;

    /**
     * 交货时间几分钟.
     */
    @JsonProperty("time")
    private Long time;
}
