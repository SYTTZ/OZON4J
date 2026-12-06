package io.github.syttz.ozon4j.model.fbsr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 更多信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbsPostingShipV4RequestWith {

    /**
     * 为了了解更多信息,请发送{@code true}.
     */
    @JsonProperty("additional_data")
    private Boolean additionalData;
}
