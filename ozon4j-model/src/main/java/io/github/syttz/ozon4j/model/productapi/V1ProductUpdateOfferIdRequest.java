package io.github.syttz.ozon4j.model.productapi;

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
public class V1ProductUpdateOfferIdRequest {

    /**
     * 单词的新和旧含义的对列列表.
     */
    @JsonProperty("update_offer_id")
    private List<ProductUpdateOfferIdRequestUpdateOfferId> updateOfferId;
}
