package io.github.syttz.ozon4j.model.premium;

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
public class AnalyticsFilter {

    /**
     * 排序参数. 任何属性可以从{@code dimension}和{@code metric}参数中传输,除了{@code brand}属性.
     */
    @JsonProperty("key")
    private String key;

    @JsonProperty("op")
    private FilterOp op;

    /**
     * 它们是比较的.
     */
    @JsonProperty("value")
    private String value;
}
