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
public class ProductUpdateOfferIdRequestUpdateOfferId {

    /**
     * 另一个项目.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("new_offer_id")
    private String newOfferId;

    /**
     * 这是一件旧的东西.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("offer_id")
    private String offerId;
}
