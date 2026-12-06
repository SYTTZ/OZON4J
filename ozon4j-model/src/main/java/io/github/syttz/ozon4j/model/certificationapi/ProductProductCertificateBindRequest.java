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
public class ProductProductCertificateBindRequest {

    /**
     * 文件的标识符,在它上传时被赋予.
     */
    @JsonProperty("certificate_id")
    private Long certificateId;

    /**
     * 产品认证符的系列在Ozon系统中 {@code product_id},
     *
     * 已废弃
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    /**
     * 产品标识符名单在Ozon  SKU系统中,该证书属于这些标识符.
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
