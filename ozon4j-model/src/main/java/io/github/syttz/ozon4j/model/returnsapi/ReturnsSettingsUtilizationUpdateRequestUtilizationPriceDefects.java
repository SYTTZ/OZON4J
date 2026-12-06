package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 缺陷商品的最大自动化价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsSettingsUtilizationUpdateRequestUtilizationPriceDefects {

    /**
     * 如果缺陷的商品的自动利用已 включена，则为 {@code true}
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 如果是{@code enabled = true},则必须设置.
     */
    @JsonProperty("value")
    private Long value;
}
