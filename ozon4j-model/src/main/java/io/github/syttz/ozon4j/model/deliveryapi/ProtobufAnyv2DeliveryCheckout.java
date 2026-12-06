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
public class ProtobufAnyv2DeliveryCheckout {

    /**
     * 传输协议的类型.
     */
    @JsonProperty("@type")
    private String atType;

    /**
     * 错误标识符:{@code USER_DELIVERY_UNAVAILABLE}  无法向此买方供货单商品.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误的描述.
     */
    @JsonProperty("message")
    private String message;
}
