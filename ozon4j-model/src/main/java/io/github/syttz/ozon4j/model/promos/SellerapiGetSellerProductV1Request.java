package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品列表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerapiGetSellerProductV1Request {

    /**
     * 通过 [/v1/actions](#operation/Promos) 获取股票标识符.
     */
    @JsonProperty("action_id")
    private Double actionId;

    /**
     * 页面上的答案数量.
     */
    @JsonProperty("limit")
    private Double limit;

    /**
     * 页面上最后值的标识符.
     */
    @JsonProperty("last_id")
    private Double lastId;
}
