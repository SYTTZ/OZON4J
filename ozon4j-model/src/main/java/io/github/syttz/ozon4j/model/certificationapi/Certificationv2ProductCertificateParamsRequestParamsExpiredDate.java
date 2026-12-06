package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书的有效期信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Certificationv2ProductCertificateParamsRequestParamsExpiredDate {

    @JsonProperty("date")
    private GoogletypeDate date;

    /**
     * 如果证书是无限期的. 如果指定了{@code date},请不要传输设置.，则为 {@code true}
     */
    @JsonProperty("infinite")
    private Boolean infinite;
}
