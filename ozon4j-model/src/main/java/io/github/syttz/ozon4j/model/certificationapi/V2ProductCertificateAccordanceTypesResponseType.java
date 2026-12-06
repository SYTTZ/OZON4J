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
public class V2ProductCertificateAccordanceTypesResponseType {

    /**
     * 符合要求类型的代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 要求符合性类型的描述.
     */
    @JsonProperty("title")
    private String title;
}
