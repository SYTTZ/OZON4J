package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 信息以快递方式运送货物.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Sellerreturnsv1GetReturnsListResponseReturnsItemCourierDelivery {

    /**
     * 运输未成功的数量.
     */
    @JsonProperty("failed_attempts")
    private Integer failedAttempts;

    /**
     * 运输尝试数量.
     */
    @JsonProperty("total_attempts")
    private Integer totalAttempts;
}
