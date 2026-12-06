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
public class Certificationv2ProductCertificateOptionsResponseOptionVariant {

    /**
     * 参数值的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 参数的值.
     */
    @JsonProperty("value")
    private String value;
}
