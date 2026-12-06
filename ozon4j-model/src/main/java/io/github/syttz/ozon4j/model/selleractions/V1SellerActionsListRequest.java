package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsListRequest {

    /**
     * 股票的标识符.
     */
    @JsonProperty("action_ids")
    private List<Long> actionIds;

    /**
     * 活动机械: - {@code DISCOUNT} 折扣; - {@code VOUCHER_DISCOUNT} 折扣按促销码; - {@code DISCOUNT_WITH_CONDITION} 折扣订单金额; - {@code INSTALLMENT} 无利息分期; - {@code INDIVIDUAL_DISCOUNT_BY_PRODUCTS} 销售者的奖金; - {@code OZON_ACCOUNT_DISCOUNT} 加大折扣与银行奥森卡; - {@code MULTI_LEVEL_DISCOUNT_ON_AMOUNT} 多层次折扣金额.
     */
    @JsonProperty("action_type")
    private List<SellerActionsListRequestActionTypeEnum> actionType;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * 股票名称搜索.
     *
     * 长度：至少 3 个字符。
     */
    @JsonProperty("search")
    private String search;

    /**
     * 股票的状态: - {@code ACTIVE} 活跃; - {@code ENDED} 完成; - {@code PLANNED} 计划; - {@code PAUSED} 暂停.
     */
    @JsonProperty("status")
    private List<SellerActionsListRequestStatusEnum> status;
}
