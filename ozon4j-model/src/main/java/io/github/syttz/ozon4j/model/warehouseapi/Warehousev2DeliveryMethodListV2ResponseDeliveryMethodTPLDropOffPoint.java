package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于停机点的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Warehousev2DeliveryMethodListV2ResponseDeliveryMethodTPLDropOffPoint {

    /**
     * 停机场的地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("address_coordinates")
    private Warehousev2DeliveryMethodListV2ResponseDeliveryMethodTPLDropOffPointAddressCoordinates addressCoordinates;

    /**
     * 交通公司系统中的一个点的下降代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 停机场的名称.
     */
    @JsonProperty("name")
    private String name;
}
