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
public class V1GetDeliveryMethodReturnSettingsV1Request {

    /**
     * 输送方式标识符. 通过 [/v2/delivery-method/list]#operation/WarehouseAPI_DeliveryMethodListV2获取参数值.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;
}
