package io.github.syttz.ozon4j.model.sellerinfo;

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
public class SellerInfoResponseRating {

    @JsonProperty("current_value")
    private RatingValueCurrent currentValue;

    /**
     * 评级名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("past_value")
    private RatingValuePast pastValue;

    /**
     * 评级名字在系统中.
     */
    @JsonProperty("rating")
    private String rating;

    @JsonProperty("status")
    private RatingStatusEnum status;

    @JsonProperty("value_type")
    private SellerInfoResponseRatingTypeEnum valueType;
}
