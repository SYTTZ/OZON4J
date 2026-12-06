package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFBSUpdateReturnPointListResponse {

    /**
     * 标志着,并非所有回归点都回复了.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 返回点可供选择的标志.
     */
    @JsonProperty("is_selected_point_available")
    private Boolean isSelectedPointAvailable;

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 返回点的列表.
     */
    @JsonProperty("points")
    private List<V1WarehouseFBSUpdateReturnPointListResponseReturnPoint> points;
}
