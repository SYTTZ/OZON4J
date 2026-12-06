package io.github.syttz.ozon4j.model.fbowarehouse;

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
public class V1WarehouseOZONListResponseWarehouse {

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 仓库的简称.
     */
    @JsonProperty("short_name")
    private String shortName;

    /**
     * 仓库的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 储备区的钟带.
     */
    @JsonProperty("timezone")
    private String timezone;

    /**
     * 如果活动仓库，则为 {@code true}
     */
    @JsonProperty("is_active")
    private Boolean isActive;

    @JsonProperty("warehouse_type")
    private WarehouseOZONListResponseWarehouseWarehouseTypeEnum warehouseType;

    /**
     * 国家的代码是ISO 3166-1数字格式的.
     */
    @JsonProperty("country_iso_numeric")
    private Integer countryIsoNumeric;

    /**
     * 如果库类型 跨码库，则为 {@code true}
     */
    @JsonProperty("is_cross_dock")
    private Boolean isCrossDock;

    /**
     * 如果仓库类型  分类中心，则为 {@code true}
     */
    @JsonProperty("is_distribution_center")
    private Boolean isDistributionCenter;

    /**
     * 如果库存使用电子文件流通，则为 {@code true}
     */
    @JsonProperty("is_edo")
    private Boolean isEdo;

    /**
     * 如果仓库类型 新鲜，则为 {@code true}
     */
    @JsonProperty("is_express")
    private Boolean isExpress;

    /**
     * 如果库存可供供应，则为 {@code true}
     */
    @JsonProperty("is_for_supply")
    private Boolean isForSupply;
}
