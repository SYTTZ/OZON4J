package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 选器可以查找运输方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CarriageDeliveryListV2RequestFilter {

    /**
     * 对于 realFBS存储器,使用 [/v2/delivery-method/list]#operation/WarehouseAPI_DeliveryMethodListV2) 来获取.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 发货日期. 默认的时间是当前日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("departure_date")
    private String departureDate;
}
