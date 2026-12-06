package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 操作中出现了错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetWarehouseFBSOperationStatusResponseError {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误的描述.
     */
    @JsonProperty("message")
    private String message;
}
