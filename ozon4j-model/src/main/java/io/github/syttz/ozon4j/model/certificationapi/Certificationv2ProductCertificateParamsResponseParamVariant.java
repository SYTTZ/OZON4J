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
public class Certificationv2ProductCertificateParamsResponseParamVariant {

    /**
     * 参数值的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 如果是{@code params.name = CERTIFICATE_COUNTRY},则可以返回{@code NotEAEU}的值. 这意味着可以将任何发行证件的国家的代码传输到{@code params.certificate_country}.
     */
    @JsonProperty("value")
    private String value;
}
