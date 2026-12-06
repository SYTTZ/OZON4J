package io.github.syttz.ozon4j.model.promos;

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
public class SellerapiProductV1ResponseProductDeactivate {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Double productId;

    /**
     * 商品未被删除的原因.
     */
    @JsonProperty("reason")
    private String reason;
}
