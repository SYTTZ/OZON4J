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
public class V1Rating {

    /**
     * 排名的门值,之后销售将被封锁.
     */
    @JsonProperty("danger_threshold")
    private Double dangerThreshold;

    /**
     * 参与Premium计划的评级门值.
     */
    @JsonProperty("premium_threshold")
    private Double premiumThreshold;

    /**
     * 评级系统名称.
     */
    @JsonProperty("rating")
    private String rating;

    /**
     * 排名值列表.
     */
    @JsonProperty("values")
    private List<RatingValue> values;

    /**
     * 排名的门值,之后会出现可能的封锁警告.
     */
    @JsonProperty("warning_threshold")
    private Double warningThreshold;
}
