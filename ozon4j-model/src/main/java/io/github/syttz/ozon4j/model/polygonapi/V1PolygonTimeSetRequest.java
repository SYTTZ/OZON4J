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
public class V1PolygonTimeSetRequest {

    /**
     * 现在的交货时间是几分钟.
     */
    @JsonProperty("current_time")
    private V1PolygonTimeSetRequestCurrenttime currentTime;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 新的交货时间将在几分钟内.
     */
    @JsonProperty("new_time")
    private V1PolygonTimeSetRequestNewtime newTime;

    /**
     * 标识别站点.
     */
    @JsonProperty("polygon_id")
    private Long polygonId;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
