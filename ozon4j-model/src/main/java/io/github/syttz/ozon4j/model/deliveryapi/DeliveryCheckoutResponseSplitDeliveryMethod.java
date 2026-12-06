package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryCheckoutResponseSplitDeliveryMethod {

    /**
     * 转移到分钟的交货时间.
     */
    @JsonProperty("delivery_time_zone_offset")
    private Long deliveryTimeZoneOffset;

    @JsonProperty("delivery_type")
    private DeliveryMethodDeliveryTypeEnum deliveryType;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 交货方式的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 时间段.
     */
    @JsonProperty("timeslots")
    private List<DeliveryMethodTimeslot> timeslots;

    @JsonProperty("unavailable_reason")
    private DeliveryCheckoutResponseUnavailableReasonEnum unavailableReason;

    /**
     * 仓库钟带移动在几分钟内.
     */
    @JsonProperty("warehouse_time_zone_offset")
    private Long warehouseTimeZoneOffset;
}
