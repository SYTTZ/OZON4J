package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Certificationv2ProductCertificateProductsListV2RequestFilter {

    /**
     * 检查状态: - {@code awaiting_verification} 等待检查; - {@code approved} 检查通过; - {@code declined} 检查未通过; - {@code background_check} 在检查中.
     */
    @JsonProperty("status")
    private String status;
}
