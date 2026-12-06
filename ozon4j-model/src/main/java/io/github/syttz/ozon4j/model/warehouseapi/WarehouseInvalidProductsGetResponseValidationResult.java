package io.github.syttz.ozon4j.model.warehouseapi;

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
public class WarehouseInvalidProductsGetResponseValidationResult {

    @JsonProperty("item")
    private ValidationResultItem item;

    @JsonProperty("state")
    private ValidationResultItemStateEnum state;

    /**
     * 错误信息.
     */
    @JsonProperty("validation_errors")
    private List<ValidationResultValidationError> validationErrors;
}
