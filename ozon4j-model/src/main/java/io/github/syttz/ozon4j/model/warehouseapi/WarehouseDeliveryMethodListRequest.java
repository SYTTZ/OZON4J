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
public class WarehouseDeliveryMethodListRequest {

    @JsonProperty("filter")
    private DeliveryMethodListRequestFilter filter;

    /**
     * 答案中的元素数量. 最多是50,最少是1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;
}
