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
public class V5FbsPostingProductExemplarValidateV5ResponseProduct {

    /**
     * 这是错误代码.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 关于本件的信息.
     */
    @JsonProperty("exemplars")
    private List<V5FbsPostingProductExemplarValidateV5ResponseProductExemplar> exemplars;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 检查结果:{@code true},如果所有标本的代码符合要求.
     */
    @JsonProperty("valid")
    private Boolean valid;
}
