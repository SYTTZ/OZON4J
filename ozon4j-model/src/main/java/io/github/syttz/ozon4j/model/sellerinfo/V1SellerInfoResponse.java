package io.github.syttz.ozon4j.model.sellerinfo;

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
public class V1SellerInfoResponse {

    @JsonProperty("company")
    private SellerInfoResponseCompany company;

    /**
     * 排名列表.
     */
    @JsonProperty("ratings")
    private List<SellerInfoResponseRating> ratings;

    @JsonProperty("subscription")
    private SellerInfoResponseSubscription subscription;
}
