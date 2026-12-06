package io.github.syttz.ozon4j.model.warehouseapi;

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
public class DeliveryMethodListResponseDeliveryMethod {

    /**
     * 卖家的标识符.
     */
    @JsonProperty("company_id")
    private Long companyId;

    /**
     * 交货方式的创建日期和时间.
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
     * 卖家需要收到订单的时间.
     */
    @JsonProperty("cutoff")
    private String cutoff;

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
     * 交货服务的标识符.
     */
    @JsonProperty("provider_id")
    private Long providerId;

    /**
     * 根据仓库设置,最少的时间是几分钟.
     */
    @JsonProperty("sla_cut_in")
    private Long slaCutIn;

    /**
     * 运输方式状态: - {@code NEW} 创建, - {@code EDITED} 编辑, - {@code ACTIVE} 活跃, - {@code DISABLED} 不活跃.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 交付服务的标识符.
     */
    @JsonProperty("template_id")
    private Long templateId;

    /**
     * 交货方式最后一次更新的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
