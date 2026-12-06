package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 搜索设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseFBSCreateReturnPointListRequestSearch {

    /**
     * 返回点的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 返回点类型: - {@code PVZ} 订单发送点; - {@code PPZ} 订单接收点; - {@code SC} 分类中心.
     */
    @JsonProperty("types")
    private List<V1WarehouseFBSCreateReturnPointListRequestSearchReturnPointTypeEnum> types;
}
