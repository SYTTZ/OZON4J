package io.github.syttz.ozon4j.model.deliveryapi;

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
public class DeliveryCheckoutResponseSplit {

    @JsonProperty("commissions")
    private DeliveryCheckoutResponseSplitCommissions commissions;

    @JsonProperty("delivery_method")
    private DeliveryCheckoutResponseSplitDeliveryMethod deliveryMethod;

    @JsonProperty("delivery_schema")
    private DeliveryCheckoutResponseV2SplitDeliverySchemaEnum deliverySchema;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<DeliveryCheckoutResponseSplitItem> items;

    @JsonProperty("unavailable_reason")
    private DeliveryCheckoutResponseUnavailableReasonEnum unavailableReason;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
