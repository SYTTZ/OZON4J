package io.github.syttz.ozon4j.model.draftdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbpDraftDropOffPointListResponseDropOffPoint {

    /**
     * 城市.
     */
    @JsonProperty("city")
    private String city;

    /**
     * 停机点的标识符.
     */
    @JsonProperty("drop_off_point_id")
    private Long dropOffPointId;

    /**
     * 快速发货日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("nearest_drop_off_date")
    private OffsetDateTime nearestDropOffDate;

    /**
     * 停机场的地址.
     */
    @JsonProperty("point_address")
    private String pointAddress;

    /**
     * 唯一的省份标识符.
     */
    @JsonProperty("province_uuid")
    private String provinceUuid;
}
