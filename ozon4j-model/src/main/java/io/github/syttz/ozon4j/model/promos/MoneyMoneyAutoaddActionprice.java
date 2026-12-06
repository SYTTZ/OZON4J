package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的限值. 商品卡上的限值价格将在{@code auto_add_date}日期上进行更改,即使之前确定了限值价格. 如果价值小于股票的限值, 弹性增强或 最大增强,如果超过,我们将商品从股票中删除. 如果传输不完整的数量,价格将会大大圆.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MoneyMoneyAutoaddActionprice {

    /**
     * 金额.
     */
    @JsonProperty("amount")
    private String amount;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;
}
