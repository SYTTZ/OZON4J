package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 附带证书的商品.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ProductCertificateProductsListResponseResult {

    /**
     * 商品列表.
     */
    @JsonProperty("items")
    private List<ProductCertificateProductsListResponseProduct> items;

    /**
     * 发现的商品数量.
     */
    @JsonProperty("count")
    private Long count;
}
