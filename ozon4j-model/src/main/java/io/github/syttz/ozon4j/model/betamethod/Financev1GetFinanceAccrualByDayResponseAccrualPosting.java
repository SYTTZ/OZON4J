package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 运输费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayResponseAccrualPosting {

    /**
     * 销售模式.
     */
    @JsonProperty("delivery_schema")
    private String deliverySchema;

    /**
     * 快速到达.
     */
    @JsonProperty("delivery_speed")
    private Integer deliverySpeed;

    /**
     * 货物数据.
     */
    @JsonProperty("products")
    private List<Financev1GetFinanceAccrualByDayResponseAccrualPostingProduct> products;
}
