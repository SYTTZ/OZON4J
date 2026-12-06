package io.github.syttz.ozon4j.model.reviewapibeta;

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
public class Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest {

    /**
     * 在Ozon系统中的商品标识符
     */
    @JsonProperty("skus")
    private List<Long> skus;

    /**
     * 每个商品的评价目标.
     *
     * 取值范围：最小值 1。
     */
    @JsonProperty("target")
    private Integer target;
}
