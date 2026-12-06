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
public class V1ProductActionTimerStatusRequest {

    /**
     * 标识符名单在 Ozon 系统中的商品标识符名单
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("product_ids")
    private List<Long> productIds;
}
