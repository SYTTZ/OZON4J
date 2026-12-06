package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物位置编辑期限规则.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckEditDeadlineExpireRule {

    /**
     * 如果规则适用于当前的供应，则为 {@code true}
     */
    @JsonProperty("is_applicable")
    private Boolean isApplicable;

    /**
     * 如果规则是必须的当前供应，则为 {@code true}
     */
    @JsonProperty("is_required")
    private Boolean isRequired;

    /**
     * 如果编辑的最后期限未到，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
