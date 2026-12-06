package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 注意：文档要求 `operation_idd` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv1CargoesLabelTransportStatusRequest {

    /**
     * 运行标识符是从 [/v1/cargoes/label/transport/create](#operation/CargoesLabelTransportCreate) 的方法.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
