package io.github.syttz.ozon4j.model.fbotransport;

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
public class Cargoesv1CargoesTransportCreateStatusResponse {

    /**
     * 运输货物位置的错误: - {@code SUPPLY_NOT_FOUND}  交付未找到; - {@code WAREHOUSE_LIMITS_EXCEED}  超出仓库的限制; - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR}  交付申请不属于法人; - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY}  交付申请不属于卖家; - {@code PALLET_SUPPLY_CONTAINS_BOXES}  货物包装不能包含盒子; - {@code SUPPLY_CARGOES_IS_FINALIZED}  无法编辑交付申请; - {@code SUPPLY_CARGOES_LOCKED}  其他过程阻止交付货物位置的编辑; - {@code OPERATION_NOT_FOUND}  没有找到操作; - ZZX108  无法编辑装载的交付箱; - ZZX109
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv1CargoesTransportCreateStatusResponseErrorReasonsEnum> errorReasons;

    @JsonProperty("result")
    private Cargoesv1CargoesTransportCreateStatusResponseResult result;

    @JsonProperty("status")
    private Cargoesv1CargoesTransportCreateStatusResponseStatusEnum status;
}
