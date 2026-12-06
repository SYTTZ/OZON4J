package io.github.syttz.ozon4j.model.warehouseapi;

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
public class V1GetWarehouseFBSOperationStatusResponse {

    @JsonProperty("error")
    private GetWarehouseFBSOperationStatusResponseError error;

    @JsonProperty("result")
    private GetWarehouseFBSOperationStatusResponseResult result;

    @JsonProperty("status")
    private GetWarehouseFBSOperationStatusResponseStatusEnum status;

    @JsonProperty("type")
    private GetWarehouseFBSOperationStatusResponseTypeEnum type;
}
