package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Certificationv2ProductCertificateProductsListV2Response {

    /**
     * 产品是与证书相关的.
     */
    @JsonProperty("products")
    private List<Certificationv2ProductCertificateProductsListV2ResponseProduct> products;

    /**
     * 总数是与证书相关的商品.
     */
    @JsonProperty("total")
    private Long total;
}
