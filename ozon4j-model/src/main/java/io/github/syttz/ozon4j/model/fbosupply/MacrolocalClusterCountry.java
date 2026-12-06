package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于集团国家的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MacrolocalClusterCountry {

    /**
     * 国家的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 您的标识符.
     */
    @JsonProperty("uid")
    private String uid;
}
