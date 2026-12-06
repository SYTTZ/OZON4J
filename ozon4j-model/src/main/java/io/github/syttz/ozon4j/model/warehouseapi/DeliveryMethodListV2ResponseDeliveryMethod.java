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
public class DeliveryMethodListV2ResponseDeliveryMethod {

    /**
     * 交货方式的创建日期.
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
     * 如果快速送货可用 Ozon Express，则为 {@code true}
     */
    @JsonProperty("is_express")
    private Boolean isExpress;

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
     * 运输方法状态: - {@code NEW} 创建, - {@code EDITED} 编辑, - {@code ACTIVE} 活跃, - {@code DISABLED} 不活跃, - {@code WAITING} 在检查中, - {@code BROKEN} 有错误.
     *
     * 默认值：NEW
     */
    @JsonProperty("status")
    private String status;

    /**
     * 交付服务的标识符.
     */
    @JsonProperty("template_id")
    private Long templateId;

    @JsonProperty("tpl_dropoff_point")
    private Warehousev2DeliveryMethodListV2ResponseDeliveryMethodTPLDropOffPoint tplDropoffPoint;

    /**
     * 交付服务的集成类型: - {@code aggregator} 外交付,Ozon注册订单; - {@code 3pl_tracking} 外交付,卖家注册订单; - {@code non_integrated} 卖家力量的交付; - {@code hybrid} 混合集成.
     */
    @JsonProperty("tpl_integration_type")
    private String tplIntegrationType;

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
