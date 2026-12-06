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
public class V5FbsPostingProductExemplarValidateV5RequestProduct {

    /**
     * 关于本件的信息.
     */
    @JsonProperty("exemplars")
    private List<V5FbsPostingProductExemplarValidateV5RequestProductExemplar> exemplars;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;
}
