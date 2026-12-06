package io.github.syttz.ozon4j.model.pricesstocks;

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
public class Productv1GetProductInfoStocksByWarehouseFboRequest {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 答案中的数值.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 卖家系统中的商品标识符
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("offer_ids")
    private List<String> offerIds;

    /**
     * 在Ozon系统中的商品标识符
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
