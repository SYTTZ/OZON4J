package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 运输方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryPointInfoResponsePointDeliveryMethodDeliveryType {

    /**
     * 运输方式标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 运输方式的名称.
     */
    @JsonProperty("name")
    private String name;
}
