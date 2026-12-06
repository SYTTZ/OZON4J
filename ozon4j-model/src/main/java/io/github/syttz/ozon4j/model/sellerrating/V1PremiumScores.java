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
public class V1PremiumScores {

    /**
     * 评级名称.
     */
    @JsonProperty("rating")
    private String rating;

    /**
     * 罚款分的信息.
     */
    @JsonProperty("scores")
    private List<PremiumScoresScore> scores;
}
