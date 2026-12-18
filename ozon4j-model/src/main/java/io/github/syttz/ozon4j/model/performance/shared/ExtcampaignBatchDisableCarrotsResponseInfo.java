package io.github.syttz.ozon4j.model.performance.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация об операции.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignBatchDisableCarrotsResponseInfo {

    @JsonProperty("error")
    private CarrotsCarrotError error;

    /**
     * {@code true}, если продвижение отключено.
     */
    @JsonProperty("isDisabled")
    private Boolean isDisabled;
}
