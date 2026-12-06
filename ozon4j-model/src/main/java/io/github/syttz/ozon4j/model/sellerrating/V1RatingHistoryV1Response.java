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
public class V1RatingHistoryV1Response {

    /**
     * 罚款分数的信息在Premium程序中.
     */
    @JsonProperty("premium_scores")
    private List<V1PremiumScores> premiumScores;

    /**
     * 关于销售人员评级的信息.
     */
    @JsonProperty("ratings")
    private List<V1Rating> ratings;
}
