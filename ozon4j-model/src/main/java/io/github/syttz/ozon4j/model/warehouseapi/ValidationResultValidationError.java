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
public class ValidationResultValidationError {

    @JsonProperty("characteristic")
    private ValidationErrorCharacteristicEnum characteristic;

    @JsonProperty("restriction_price")
    private V1Money restrictionPrice;

    /**
     * 根据体积和重量特征的限制值  OVH.
     */
    @JsonProperty("restriction_vwc")
    private Double restrictionVwc;

    /**
     * 限制的订单交付服务的标识符.
     */
    @JsonProperty("template_id")
    private Integer templateId;

    @JsonProperty("type")
    private ValidationResultValidationErrorTypeEnum type;
}
