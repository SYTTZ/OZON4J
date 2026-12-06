package io.github.syttz.ozon4j.model.fbsr;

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
public class V5FbsPostingProductExemplarStatusV5ResponseProduct {

    /**
     * 关于本件的信息.
     */
    @JsonProperty("exemplars")
    private List<V5FbsPostingProductExemplarStatusV5ResponseProductExemplar> exemplars;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 如果商品可以被入，则为 {@code true}
     */
    @JsonProperty("sealing_allowed")
    private Boolean sealingAllowed;
}
