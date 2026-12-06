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
public class ProductProductCertificateAccordanceTypesResponseType {

    /**
     * 文件的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 参考书的重要性.
     */
    @JsonProperty("value")
    private String value;
}
