package io.github.syttz.ozon4j.model.rfbs;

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
public class V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest {

    /**
     * 给快递员留言.
     *
     * 长度：最多 3000 个字符。
     */
    @JsonProperty("courier_comment")
    private String courierComment;

    /**
     * 如果如果是{@code is_courier_phone_same_as_warehouse = true},当前的电话号码将显示在{@code courier_phones}，则为 {@code true}
     *
     * 默认值：true
     */
    @JsonProperty("is_courier_phone_same_as_warehouse")
    private Boolean isCourierPhoneSameAsWarehouse;

    /**
     * 电话号码是为了联系快递员.
     *
     * 格式：+7(XXX)XXX-XX-XX
     */
    @JsonProperty("courier_phones")
    private List<String> courierPhones;

    /**
     * 时间要组装.
     */
    @JsonProperty("cut_in")
    private V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestCutin cutIn;

    /**
     * 如果送送Ozon Express到Ozon交付点，则为 {@code true}
     */
    @JsonProperty("deliver_to_pvz")
    private Boolean deliverToPvz;

    @JsonProperty("delivery_costs")
    private V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestDeliveryCosts deliveryCosts;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 交货方式的名称.
     *
     * 长度：最多 100 个字符。
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("return_settings")
    private V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestReturnSettings returnSettings;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
