package io.github.syttz.ozon4j.model.polygonapi;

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
public class Polygonv1PolygonBindRequest {

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Integer deliveryMethodId;

    /**
     * 列出了场地.
     */
    @JsonProperty("polygons")
    private List<PolygonBindRequestpolygon> polygons;

    @JsonProperty("warehouse_location")
    private PolygonBindRequestwhlocation warehouseLocation;
}
