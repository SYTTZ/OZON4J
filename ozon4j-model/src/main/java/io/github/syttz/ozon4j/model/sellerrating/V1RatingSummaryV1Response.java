package io.github.syttz.ozon4j.model.sellerrating;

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
public class V1RatingSummaryV1Response {

    /**
     * 排名组列表.
     */
    @JsonProperty("groups")
    private List<RatingSummaryV1ResponseGroup> groups;

    /**
     * 如果过去14天没有销售,则参数字段将是空的.
     */
    @JsonProperty("localization_index")
    private List<RatingSummaryV1ResponseLocalIndex> localizationIndex;

    /**
     * 这表明罚款比分已经超过了.
     */
    @JsonProperty("penalty_score_exceeded")
    private Boolean penaltyScoreExceeded;

    /**
     * 预示用户有 [Premium]https://seller-edu.ozon.ru/seller-rating/about-rating/premium-program).
     */
    @JsonProperty("premium")
    private Boolean premium;

    /**
     * 预示用户已获得 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus).
     */
    @JsonProperty("premium_plus")
    private Boolean premiumPlus;
}
