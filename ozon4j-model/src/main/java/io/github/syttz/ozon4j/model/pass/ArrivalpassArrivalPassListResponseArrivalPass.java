package io.github.syttz.ozon4j.model.pass;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class ArrivalpassArrivalPassListResponseArrivalPass {

    /**
     * 通过标识符.
     */
    @JsonProperty("arrival_pass_id")
    private Long arrivalPassId;

    /**
     * 我们来这里是为了什么.
     */
    @JsonProperty("arrival_reasons")
    private List<String> arrivalReasons;

    /**
     * 进入日期和时间是UTC格式.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("arrival_time")
    private OffsetDateTime arrivalTime;

    /**
     * 车手的身份.
     */
    @JsonProperty("driver_name")
    private String driverName;

    /**
     * 司机的电话号码.
     */
    @JsonProperty("driver_phone")
    private String driverPhone;

    /**
     * 发货地点的标识符.
     */
    @JsonProperty("dropoff_point_id")
    private Long dropoffPointId;

    /**
     * 如果申请已有效，则为 {@code true}
     */
    @JsonProperty("is_active")
    private Boolean isActive;

    /**
     * 这是车号.
     */
    @JsonProperty("vehicle_license_plate")
    private String vehicleLicensePlate;

    /**
     * 这是一辆车.
     */
    @JsonProperty("vehicle_model")
    private String vehicleModel;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
