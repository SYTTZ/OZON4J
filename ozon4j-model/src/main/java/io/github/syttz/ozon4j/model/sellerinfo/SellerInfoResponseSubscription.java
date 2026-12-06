package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 签名.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerInfoResponseSubscription {

    /**
     * 如果有订阅，则为 {@code true}
     */
    @JsonProperty("is_premium")
    private Boolean isPremium;

    @JsonProperty("type")
    private SellerInfoResponseSubscriptionTypeEnum type;
}
