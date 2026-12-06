package io.github.syttz.ozon4j.model.deliveryapi;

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
public class V1DeliveryPointInfoResponsePoint {

    @JsonProperty("delivery_method")
    private DeliveryPointInfoResponsePointDeliveryMethod deliveryMethod;

    /**
     * 如果现有自出口点，则为 {@code true}
     */
    @JsonProperty("enabled")
    private Boolean enabled;
}
