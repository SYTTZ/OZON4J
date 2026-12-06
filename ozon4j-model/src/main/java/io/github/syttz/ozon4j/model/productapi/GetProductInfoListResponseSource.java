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
public class GetProductInfoListResponseSource {

    /**
     * 产品的创建日期.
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
     * 量子列表,有商品.
     */
    @JsonProperty("quant_code")
    private String quantCode;

    @JsonProperty("shipment_type")
    private SourceShipmentType shipmentType;

    /**
     * 标识符在 Ozon  SKU 上.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 销售方案: - {@code SDS}  FBO 和 FBS 具有相同的 SKU; - {@code FBO}; - {@code FBS}.
     */
    @JsonProperty("source")
    private String source;
}
