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
     * 箱的状态: - {@code 可出口}; - {@code 已经出口申请; - }已经准备出口{@code ; - }失去了{@code ; - }在路上{@code ; - }被销售者补偿{@code ; - }被利用{@code ; - }收藏{@code ; - }在SCC{@code ; - }在宅配{@code ; - }未成功的出货尝试{@code ; - }收到{@code ; - }取消{@code ; - }在退货过程{@code ; - }在出货点{@code ; - }被形成`.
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
     * 输出方式: - {@code 自带}; - {@code PVZ}; - {@code SC}; - {@code 宅配送}.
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
     * 输出申请的状态. 流量自带出货的可能含义: - {@code 创意}; - {@code 在仓库上收集}; - {@code 由仓库收集}; - {@code 完成}; - {@code 填充数据}; - {@code 被利用}. 流量中自带出货的可能含义: - {@code 创意}; - {@code 在仓库收集}; - {@code 转移到逻辑}; - {@code 通路}; - {@code 完成}; - {@code 可以取出部分}; - {@code 可以拿走一切; - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用. - {@code 可以用. - }可以用.
     */
    @JsonProperty("return_state")
    private String returnState;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 流动商品的残留类型: - {@code 可销售; - }标记的等待行动的商品; - {@code 过期; - }结,可从流动中出口.
     */
    @JsonProperty("stock_type")
    private String stockType;

    /**
     * 废弃日期.
     */
    @JsonProperty("utilization_date")
    private String utilizationDate;
}
