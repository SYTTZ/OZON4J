package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 评级状态.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1RatingStatus {

    /**
     * 标志着是否超过了封锁的评级门值.
     */
    @JsonProperty("danger")
    private Boolean danger;

    /**
     * 标志着你是否达到了参与Premium计划的门值.
     */
    @JsonProperty("premium")
    private Boolean premium;

    /**
     * 预示可能超过阻塞门值的警告.
     */
    @JsonProperty("warning")
    private Boolean warning;
}
