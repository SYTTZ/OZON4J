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
public class DeliveryPointInfoResponsePointDeliveryMethod {

    /**
     * 现在,我有个地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("address_details")
    private DeliveryMethodAddressDetails addressDetails;

    @JsonProperty("coordinates")
    private PointDeliveryMethodCoordinates coordinates;

    @JsonProperty("delivery_type")
    private DeliveryPointInfoResponsePointDeliveryMethodDeliveryType deliveryType;

    /**
     * 描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 衣柜的数量.
     */
    @JsonProperty("fitting_rooms_count")
    private Long fittingRoomsCount;

    /**
     * 假日.
     */
    @JsonProperty("holidays")
    private List<DeliveryMethodHolidays> holidays;

    /**
     * 如果节日已经满了，则为 {@code true}
     */
    @JsonProperty("holidays_filled")
    private Boolean holidaysFilled;

    /**
     * 照片.
     */
    @JsonProperty("images")
    private List<String> images;

    /**
     * 位置标识器.
     */
    @JsonProperty("location_id")
    private String locationId;

    /**
     * 卡上的点标识符.
     */
    @JsonProperty("map_point_id")
    private Long mapPointId;

    /**
     * 他们的名字.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 它们的特性.
     */
    @JsonProperty("properties")
    private List<DeliveryMethodProperties> properties;

    /**
     * 订单点的评级.
     */
    @JsonProperty("pvz_rating")
    private Long pvzRating;

    /**
     * 存储时间.
     */
    @JsonProperty("storage_period")
    private Long storagePeriod;

    /**
     * 工作时间.
     */
    @JsonProperty("working_hours")
    private List<DeliveryMethodWorkingHours> workingHours;
}
