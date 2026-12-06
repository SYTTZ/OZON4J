package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 存储库可用性信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseAvailabilityStatus {

    @JsonProperty("invalid_reason")
    private AvailabilityStatusInvalidReasonEnum invalidReason;

    @JsonProperty("state")
    private AvailabilityStatusStateEnum state;
}
