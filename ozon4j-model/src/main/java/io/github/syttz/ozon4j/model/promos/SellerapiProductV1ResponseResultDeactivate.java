package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerapiProductV1ResponseResultDeactivate {

    /**
     * 清单已被删除的商品标识符.
     */
    @JsonProperty("product_ids")
    private List<Double> productIds;

    /**
     * 没有成功删除的商品.
     */
    @JsonProperty("rejected")
    private List<SellerapiProductV1ResponseProductDeactivate> rejected;
}
