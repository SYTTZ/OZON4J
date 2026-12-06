package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品未经检查的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Reviewv1ReviewFirstReviewsCollectionProductAddResponseSkuValidationError {

    /**
     * 商品未经检查的原因.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * 在Ozon系统中的商品标识符
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
