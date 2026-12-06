package io.github.syttz.ozon4j.model.fbs;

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
public class V2FbsPostingProductCountryListResponseResult {

    /**
     * 俄罗斯语的国家名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 标签: 标签: 标签: 标签
     */
    @JsonProperty("country_iso_code")
    private String countryIsoCode;
}
