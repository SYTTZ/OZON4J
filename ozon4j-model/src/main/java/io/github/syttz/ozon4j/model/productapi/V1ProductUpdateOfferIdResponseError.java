package io.github.syttz.ozon4j.model.productapi;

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
public class V1ProductUpdateOfferIdResponseError {

    /**
     * 错误的消息.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 商品的内容,无法改变.
     */
    @JsonProperty("offer_id")
    private String offerId;
}
