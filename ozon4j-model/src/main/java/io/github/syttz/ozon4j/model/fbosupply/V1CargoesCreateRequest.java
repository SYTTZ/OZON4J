package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CargoesCreateRequest {

    /**
     * 您可以传递最多40个货物包或30个盒子.
     */
    @JsonProperty("cargoes")
    private List<V1CargoesCreateRequestCargo> cargoes;

    /**
     * 如果需要删除前面的货物位置，则为 {@code true}
     */
    @JsonProperty("delete_current_version")
    private Boolean deleteCurrentVersion;

    /**
     * 供应标识符.可以使用 [/v3/supply-order/get] (#operation/SupplyOrderGet) 方法获得.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
