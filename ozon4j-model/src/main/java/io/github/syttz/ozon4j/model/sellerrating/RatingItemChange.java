package io.github.syttz.ozon4j.model.sellerrating;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 评级变化:前一个值与当前值的关系.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RatingItemChange {

    /**
     * 评级的变化: - {@code DIRECTION_UNKNOWN} 未确定. - {@code DIRECTION_NONE} 没有变化. - {@code DIRECTION_RISE} 上升. - {@code DIRECTION_FALL} 下跌.
     */
    @JsonProperty("direction")
    private String direction;

    /**
     * 变化意味着什么? - - {@code MEANING_UNKNOWN}  不清楚. - {@code MEANING_NONE}
     */
    @JsonProperty("meaning")
    private String meaning;
}
