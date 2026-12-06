package io.github.syttz.ozon4j.model.warehouseapi;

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
public class V1ArchiveWarehouseFBSRequest {

    /**
     * 搬到档案馆的原因.
     *
     * 长度：最多 200 个字符。
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * 返回点标识符. 通过 [/v1/warehouse/fbs/update/return-point/list]#operation/WarehouseFBSUpdateReturnPointList获取参数值.
     */
    @JsonProperty("return_point_id")
    private Long returnPointId;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
