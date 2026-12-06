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
public class AnalyticsDataRowDimension {

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 名称.
     */
    @JsonProperty("name")
    private String name;
}
