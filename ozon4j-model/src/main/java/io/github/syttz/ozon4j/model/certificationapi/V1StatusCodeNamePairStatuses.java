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
public class V1StatusCodeNamePairStatuses {

    /**
     * 证书的身份代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 描述自己的身份.
     */
    @JsonProperty("name")
    private String name;
}
