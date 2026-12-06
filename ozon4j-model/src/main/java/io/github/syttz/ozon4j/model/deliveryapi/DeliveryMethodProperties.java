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
public class DeliveryMethodProperties {

    /**
     * 如果属性可用，则为 {@code true}
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 属性的名称.
     */
    @JsonProperty("name")
    private String name;
}
