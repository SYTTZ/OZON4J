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
public class ProductCertificateUnbindResponseItem {

    /**
     * 关于产品扣留时出现错误的消息.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 货物是否被扣除证书: - {@code true} 被扣除, - {@code false} 没有被扣除.
     */
    @JsonProperty("updated")
    private Boolean updated;
}
