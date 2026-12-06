package io.github.syttz.ozon4j.model.deliveryapi;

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
public class RpcStatusv2DeliveryCheckout {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private Integer code;

    /**
     * 更多关于错误的信息.
     */
    @JsonProperty("details")
    private List<ProtobufAnyv2DeliveryCheckout> details;

    /**
     * 错误的描述.
     */
    @JsonProperty("message")
    private String message;
}
