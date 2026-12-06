package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 您或第三方服务供货单送货方式信息.
 *
 * 注意：文档要求 `delivery_costs` 必填，但没有给出它的定义，已忽略。
 *
 * 注意：文档要求 `courier_phones` 必填，但没有给出它的定义，已忽略。
 *
 * 注意：文档要求 `deliver_to_pvz` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethod {

    /**
     * 快速运送到货物.
     *
     * 取值范围：最小值 5，最大值 45。
     */
    @JsonProperty("courier_cutoff")
    private Long courierCutoff;

    /**
     * 时间要组装.
     */
    @JsonProperty("cut_in")
    private V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodCutin cutIn;

    /**
     * 通过 [/v1/polygon/create] (#operation/PolygonAPI_CreatePolygon) 创建的交货标,每个标记时刻.
     */
    @JsonProperty("delivery_polygons")
    private List<DeliveryMethodDeliveryPolygon> deliveryPolygons;

    /**
     * 交货方式的名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("return_settings")
    private V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodReturnSettings returnSettings;
}
