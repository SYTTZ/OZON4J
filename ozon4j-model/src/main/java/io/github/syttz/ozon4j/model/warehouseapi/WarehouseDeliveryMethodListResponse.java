package io.github.syttz.ozon4j.model.warehouseapi;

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
public class WarehouseDeliveryMethodListResponse {

    /**
     * 仅有一些交货方式返回了查询: - {@code true} 使用新的 {@code offset}参数再次查询,以获得其余方法; - {@code false} 答案包含了所有按查询的交货方式.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 查询结果.
     */
    @JsonProperty("result")
    private List<DeliveryMethodListResponseDeliveryMethod> result;
}
