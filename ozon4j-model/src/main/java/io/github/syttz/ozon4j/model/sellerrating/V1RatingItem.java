package io.github.syttz.ozon4j.model.sellerrating;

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
public class V1RatingItem {

    @JsonProperty("change")
    private RatingItemChange change;

    /**
     * 现在的评级.
     */
    @JsonProperty("current_value")
    private Double currentValue;

    /**
     * 评级名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 之前的评级值.
     */
    @JsonProperty("past_value")
    private Double pastValue;

    /**
     * 评级名字在系统中.
     */
    @JsonProperty("rating")
    private String rating;

    /**
     * 评级值必须是什么,才能被认为是好的: - {@code UNKNOWN_DIRECTION} 未确定. - {@code NEUTRAL} 不重要. - {@code HIGHER_IS_BETTER} 越高,越好. - {@code LOWER_IS_BETTER} 越低,越好.
     */
    @JsonProperty("rating_direction")
    private String ratingDirection;

    /**
     * 评级状态: - {@code UNKNOWN_STATUS} 未确定. - {@code OK} 一切都很好. - {@code WARNING} 游标需要注意. - {@code CRITICAL} 评级.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 值类型: - {@code UNKNOWN_VALUE} 未确定. - {@code INDEX} 指数. - {@code PERCENT} 百分比. - {@code TIME} 时间. - {@code RATIO} 系数. - {@code REVIEW_SCORE} 评价. - {@code COUNT} 账号.
     */
    @JsonProperty("value_type")
    private String valueType;
}
