package io.github.syttz.ozon4j.model.betamethod;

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
public class Returnv1BoxGetByBarcodeResponse {

    /**
     * 盒子的编码.
     */
    @JsonProperty("box_barcode")
    private String boxBarcode;

    /**
     * 盒子的标识符.
     */
    @JsonProperty("box_id")
    private Long boxId;

    /**
     * 货物标识符.
     */
    @JsonProperty("cargo_box_id")
    private String cargoBoxId;

    @JsonProperty("destination_warehouse")
    private Returnv1BoxGetByBarcodeResponseDestinationWarehouse destinationWarehouse;

    @JsonProperty("dimensions")
    private Returnv1BoxGetByBarcodeResponseDimensions dimensions;

    /**
     * 如果是{@code 0},则无法找到该条码.
     */
    @JsonProperty("label_barcode")
    private Long labelBarcode;

    @JsonProperty("return_type")
    private Returnv1BoxGetByBarcodeResponseReturnTypeEnum returnType;

    @JsonProperty("state")
    private Returnv1BoxGetByBarcodeResponseStateEnum state;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    @JsonProperty("type")
    private Returnv1BoxGetByBarcodeResponseTypeEnum type;

    /**
     * 最后更新日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("utilization_reason")
    private Returnv1BoxGetByBarcodeResponseUtilizationReasonEnum utilizationReason;

    /**
     * 盒子的容量是升.
     */
    @JsonProperty("volume_in_litres")
    private Double volumeInLitres;

    @JsonProperty("warehouse")
    private Returnv1BoxGetByBarcodeResponseWarehouse warehouse;

    /**
     * 盒子重量是几克.
     */
    @JsonProperty("weight")
    private Integer weight;
}
