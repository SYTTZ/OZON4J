package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 存储库供应,用{@code DIRECT}类型.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyStorageWarehouse {

    /**
     * 存储库的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 抵达仓库的日期.
     *
     * 已废弃
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("arrival_date")
    private OffsetDateTime arrivalDate;

    /**
     * 存储库的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 存储库的标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
