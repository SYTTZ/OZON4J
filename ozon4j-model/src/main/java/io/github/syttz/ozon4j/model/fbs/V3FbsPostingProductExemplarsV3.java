package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 答案包含{@code product_exemplars}字段,如果查询中显示了{@code with.product_exemplars = true}标志.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3FbsPostingProductExemplarsV3 {

    /**
     * 产品信息.
     */
    @JsonProperty("products")
    private List<V3FbsPostingExemplarProductV3> products;
}
