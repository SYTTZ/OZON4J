package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`product_id`；`skus`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ProductCertificateUnbindRequest {

    /**
     * 证书的标识符.
     */
    @JsonProperty("certificate_id")
    private Integer certificateId;

    /**
     * 需要与证书分开的 Ozon  {@code product_id}系统的商品标识符列表.
     *
     * 已废弃
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    /**
     * 需要与证书分开的Ozon  SKU系统商品标识符列表.
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
