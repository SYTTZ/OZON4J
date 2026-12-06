package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetSupplierReturnsSummaryReportResponseRow {

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 盒子的编码.
     */
    @JsonProperty("box_barcode")
    private String boxBarcode;

    /**
     * 盒子的高度是米.
     */
    @JsonProperty("box_height")
    private Double boxHeight;

    /**
     * 盒子的标识符.
     */
    @JsonProperty("box_id")
    private Long boxId;

    /**
     * 盒子的长度是米.
     */
    @JsonProperty("box_length")
    private Double boxLength;

    /**
     * 盒子的状态: - {@code доступно к вывозу}; - {@code уже в заявке на вывоз}; - {@code подготовка к вывозу}; - {@code потеряна}; - {@code в пути}; - {@code компенсировано продавцу}; - {@code утилизирована}; - {@code собрано}; - {@code на СЦ}; - {@code у курьера}; - {@code неудачная попытка доставки}; - {@code получена}; - {@code отменено}; - {@code в процессе утилизации}; - {@code в пункте выдачи}; - {@code расформирована}.
     */
    @JsonProperty("box_state")
    private String boxState;

    /**
     * 盒子的容量是升.
     */
    @JsonProperty("box_volume")
    private Double boxVolume;

    /**
     * 盒子的重量是几公斤.
     */
    @JsonProperty("box_weight")
    private Double boxWeight;

    /**
     * 盒子纬度是米.
     */
    @JsonProperty("box_width")
    private Double boxWidth;

    /**
     * 货物供出口的仓库.
     */
    @JsonProperty("clearing_warehouse_name")
    private String clearingWarehouseName;

    /**
     * 货物在电气厂,电气中心或快递商的交付日期.
     */
    @JsonProperty("delivery_date")
    private String deliveryDate;

    /**
     * 输出方式: - {@code самовывоз}; - {@code ПВЗ}; - {@code СЦ}; - {@code курьерская доставка}.
     */
    @JsonProperty("delivery_type")
    private String deliveryType;

    /**
     * 目的地仓库的地址.
     */
    @JsonProperty("destination_warehouse_address")
    private String destinationWarehouseAddress;

    /**
     * 目的地仓库的名称.
     */
    @JsonProperty("destination_warehouse_name")
    private String destinationWarehouseName;

    /**
     * 卖家自动从奥森仓库中拿走的日期.
     */
    @JsonProperty("given_out_date")
    private String givenOutDate;

    /**
     * 标志着出口申请是自动创建的.
     */
    @JsonProperty("is_auto_return")
    private Boolean isAutoReturn;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 商品的标签.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 根据Ozon的预先出口成本.
     */
    @JsonProperty("preliminary_delivery_price")
    private Double preliminaryDeliveryPrice;

    /**
     * 输出申请中的量子数量.
     */
    @JsonProperty("quant_count")
    private Integer quantCount;

    /**
     * 货运单元数量在盒子或出口申请中.
     */
    @JsonProperty("quantity_for_return")
    private Integer quantityForReturn;

    /**
     * 产品出口申请的日期.
     */
    @JsonProperty("return_created_at")
    private String returnCreatedAt;

    /**
     * 申请出口的标识符.
     */
    @JsonProperty("return_id")
    private Long returnId;

    /**
     * 输出申请的状态. 流出自带出口的可能值: - {@code создана}; - {@code собирается на складе}; - {@code собрана складом}; - {@code завершена}; - {@code заполнение данных}; - {@code утилизирована}. 流出自带出口的可能值: - {@code создаётся}; - {@code собирается на складке}; - {@code передаём в логистику}; - {@code в пути}; - {@code завершено}; - {@code можно забирать часть}; - {@code можно забирать все}; - {@code утилизирована}. 输出自带出的可能值: - ZZX114; - ZZZX115ZZ; 子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子子
     */
    @JsonProperty("return_state")
    private String returnState;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 流动货物残留类型: - {@code доступно к продаже}; - {@code маркируемые товары, ожидающие действий}; - {@code истекает срок годности}; - {@code брак, доступный к вывозу со стока}. 箱子中的货物残留类型: - {@code брак}; - {@code опознанные излишки}; - {@code неопознанные излишки без SKU}.
     */
    @JsonProperty("stock_type")
    private String stockType;

    /**
     * 废弃日期.
     */
    @JsonProperty("utilization_date")
    private String utilizationDate;
}
