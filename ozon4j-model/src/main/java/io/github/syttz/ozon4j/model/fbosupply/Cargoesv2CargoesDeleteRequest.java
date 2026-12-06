package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`cargo_ids`；`transport_cargo_ids`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv2CargoesDeleteRequest {

    /**
     * 需要删除的货物位置标识符.
     *
     * 取值范围：最大值 1500。
     */
    @JsonProperty("cargo_ids")
    private List<Long> cargoIds;

    /**
     * 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    @JsonProperty("transport_cargo_deletion_type")
    private Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum transportCargoDeletionType;

    /**
     * 需要删除的交通运输位置识别符.
     *
     * 取值范围：最大值 40。
     */
    @JsonProperty("transport_cargo_ids")
    private List<Long> transportCargoIds;
}
