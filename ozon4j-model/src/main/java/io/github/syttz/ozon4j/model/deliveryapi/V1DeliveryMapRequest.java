package io.github.syttz.ozon4j.model.deliveryapi;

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
public class V1DeliveryMapRequest {

    @JsonProperty("viewport")
    private V1DeliveryMapRequestViewport viewport;

    /**
     * 图的规模.
     *
     * 取值范围：最小值 0，最大值 19。
     */
    @JsonProperty("zoom")
    private Integer zoom;
}
