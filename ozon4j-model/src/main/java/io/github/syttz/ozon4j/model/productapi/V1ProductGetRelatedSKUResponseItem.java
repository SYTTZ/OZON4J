package io.github.syttz.ozon4j.model.productapi;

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
public class V1ProductGetRelatedSKUResponseItem {

    /**
     * 商品可用性标志: - {@code HIDDEN} 隐藏; - {@code AVAILABLE} 可用; - {@code UNAVAILABLE} 不可用, SKU 已删除.
     */
    @JsonProperty("availability")
    private String availability;

    /**
     * 删除日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("deleted_at")
    private OffsetDateTime deletedAt;

    /**
     * 交货方案: - {@code SDS} - 统一的Ozon SKU标识符; - {@code FBO} - 销售的商品标识符; - {@code FBS} - 销售的商品标识符; - {@code Crossborder} - 销售的商品标识符.
     */
    @JsonProperty("delivery_schema")
    private String deliverySchema;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
