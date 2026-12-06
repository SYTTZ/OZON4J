package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1CreateWarehouseFBSResponse {

    /**
     * 为了获得操作状态,使用 [/v1/warehouse/operation/status]#operation/GetWarehouseFBSOperationStatus.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
