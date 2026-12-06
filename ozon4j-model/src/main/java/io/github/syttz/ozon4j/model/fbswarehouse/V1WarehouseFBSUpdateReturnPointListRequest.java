package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFBSUpdateReturnPointListRequest {

    /**
     * 存储器中选择的出货地点的标识符.
     */
    @JsonProperty("current_dropoff_point_id")
    private Long currentDropoffPointId;

    /**
     * 返回点设定. 通过 [/v1/warehouse/fbs/return-mile/info]
     */
    @JsonProperty("current_return_point_id")
    private Long currentReturnPointId;

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 500。
     */
    @JsonProperty("limit")
    private Integer limit;

    @JsonProperty("search")
    private V1WarehouseFBSUpdateReturnPointListRequestSearch search;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
