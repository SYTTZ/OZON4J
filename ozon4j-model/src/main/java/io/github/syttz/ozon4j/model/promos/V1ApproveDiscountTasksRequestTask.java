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
public class V1ApproveDiscountTasksRequestTask {

    /**
     * 申请标识符.可以使用 [/v1/actions/discounts-task/list](#operation/promos_task_list) 获取.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 价格是合约的.
     */
    @JsonProperty("approved_price")
    private Double approvedPrice;

    /**
     * 卖家对申请的评论.
     */
    @JsonProperty("seller_comment")
    private String sellerComment;

    /**
     * 批准的商品最小量.
     */
    @JsonProperty("approved_quantity_min")
    private Long approvedQuantityMin;

    /**
     * 允许的商品量最大.
     */
    @JsonProperty("approved_quantity_max")
    private Long approvedQuantityMax;
}
