package io.github.syttz.ozon4j.model.fbo;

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
public class V1SupplyOrderDetailsResponse {

    /**
     * 交付申请的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_date")
    private OffsetDateTime createdDate;

    /**
     * 剩下的几秒钟时间是填写出货物数据,
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("data_filling_deadline_utc")
    private OffsetDateTime dataFillingDeadlineUtc;

    /**
     * 发货地点的标识符.
     */
    @JsonProperty("dropoff_warehouse_id")
    private Long dropoffWarehouseId;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 交付申请号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    @JsonProperty("order_tags")
    private SupplyOrderDetailsResponseOrderTags orderTags;

    @JsonProperty("state")
    private SupplyOrderDetailsResponseOrderStateEnum state;

    /**
     * 交付申请更新日期
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("state_updated_date")
    private OffsetDateTime stateUpdatedDate;

    /**
     * 关于货物信息.
     */
    @JsonProperty("supplies")
    private List<SupplyOrderDetailsResponseSupply> supplies;

    @JsonProperty("timeslot")
    private V1SupplyOrderDetailsResponseTimeslot timeslot;

    @JsonProperty("vehicle")
    private SupplyOrderDetailsResponseVehicle vehicle;
}
