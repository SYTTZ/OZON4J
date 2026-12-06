package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class GetSellerActionsV1ResponseAction {

    /**
     * 股票的标识符.
     */
    @JsonProperty("id")
    private Double id;

    /**
     * 股票的名称.
     */
    @JsonProperty("title")
    private String title;

    /**
     * 股票类型.
     */
    @JsonProperty("action_type")
    private String actionType;

    /**
     * 股票的描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 活动开始日期.
     */
    @JsonProperty("date_start")
    private String dateStart;

    /**
     * 活动结束日期.
     */
    @JsonProperty("date_end")
    private String dateEnd;

    /**
     * 商品在股票中自动增值的日期和时间.
     */
    @JsonProperty("auto_add_dates")
    private List<OffsetDateTime> autoAddDates;

    /**
     * 交易暂停日期. 如果填写了,卖家不能提高价格,改变商品列表,减少股票中的商品单位数.卖家可以降低价格,增加股票中的商品单位数.
     */
    @JsonProperty("freeze_date")
    private String freezeDate;

    /**
     * 股票可供的商品数量.
     */
    @JsonProperty("potential_products_count")
    private Double potentialProductsCount;

    /**
     * 股票的商品数量.
     */
    @JsonProperty("participating_products_count")
    private Double participatingProductsCount;

    /**
     * 你是否参与这场活动.
     */
    @JsonProperty("is_participating")
    private Boolean isParticipating;

    /**
     * 标志着买家需要一个促销代码才能参与.
     */
    @JsonProperty("is_voucher_action")
    private Boolean isVoucherAction;

    /**
     * 封锁的商品数量.
     */
    @JsonProperty("banned_products_count")
    private Double bannedProductsCount;

    /**
     * 标志着一个有目标的广告.
     */
    @JsonProperty("with_targeting")
    private Boolean withTargeting;

    /**
     * 订单的数量.
     */
    @JsonProperty("order_amount")
    private Double orderAmount;

    /**
     * 这种折扣.
     */
    @JsonProperty("discount_type")
    private String discountType;

    /**
     * 价格的比例.
     */
    @JsonProperty("discount_value")
    private Double discountValue;
}
