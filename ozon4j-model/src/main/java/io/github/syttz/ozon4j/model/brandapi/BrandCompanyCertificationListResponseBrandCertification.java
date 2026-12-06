package io.github.syttz.ozon4j.model.brandapi;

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
public class BrandCompanyCertificationListResponseBrandCertification {

    /**
     * 这是一个品牌名称.
     */
    @JsonProperty("brand_name")
    private String brandName;

    /**
     * 需要证书的标志: - {@code true}  没有证书; - {@code false}  需要证书.
     */
    @JsonProperty("has_certificate")
    private Boolean hasCertificate;
}
