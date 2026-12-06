package io.github.syttz.ozon4j.model.certificationapi;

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
public class V1StatusCodeNamePairRejection {

    /**
     * 证书被拒绝的理由.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 证明拒绝的理由.
     */
    @JsonProperty("name")
    private String name;
}
