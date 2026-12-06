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
public class Cargoesv1CargoesTransportBindResponse {

    /**
     * 连接或解锁货物位置的错误: - {@code OPERATION_NOT_FOUND} 运行未找到; - {@code OPERATION_FAILED} 运行已错误结束; - {@code SUPPLY_NOT_FOUND} 出货未找到; - {@code SUPPLY_DOES_NOT_BELONG_TO_COMPANY} 出货申请不属于卖家; - {@code SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR} 出货不属于法人; - {@code TRANSPORT_CARGOES_NOT_ENABLED_FOR_SUPPLY} 出货运载荷未包含; - {@code INVALID_SUPPLY_STATE} 出货状态不当; - {@code SUPPLY_IS_FINALIZED} 出货无法编辑; - {@code CARGO_IDS_NOT_FOUND} 出货车辆未找到; - {@code TRANSPORT_CARGO_IDS_NOT_FOUND} 出货车辆未装载; - ZT110X 出货车辆未装载.
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv1CargoesTransportBindResponseErrorReasonsEnum> errorReasons;

    /**
     * 运营标识符. 通过 [/v1/cargoes/transport/bind/status]获得运营状态.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
