package io.github.syttz.ozon4j.model.promos;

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
public class SellerapiProductIDsV1Request {

    /**
     * 通过 [/v1/actions](#operation/Promos) 获取股票标识符.
     */
    @JsonProperty("action_id")
    private Double actionId;

    /**
     * 标识符名单在 Ozon 系统中的商品标识符名单
     */
    @JsonProperty("product_ids")
    private List<Double> productIds;
}
