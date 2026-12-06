package io.github.syttz.ozon4j.model.returnapi;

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
public class GiveoutListResponseGiveoutDetails {

    /**
     * 货物数量
     */
    @JsonProperty("approved_articles_count")
    private Integer approvedArticlesCount;

    /**
     * 时间和日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 运输标识符.
     */
    @JsonProperty("giveout_id")
    private Long giveoutId;

    @JsonProperty("giveout_status")
    private V1GiveoutStatus giveoutStatus;

    /**
     * 需要从仓库中取回的商品总量.
     */
    @JsonProperty("total_articles_count")
    private Integer totalArticlesCount;

    /**
     * 仓库的地址.
     */
    @JsonProperty("warehouse_address")
    private String warehouseAddress;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
