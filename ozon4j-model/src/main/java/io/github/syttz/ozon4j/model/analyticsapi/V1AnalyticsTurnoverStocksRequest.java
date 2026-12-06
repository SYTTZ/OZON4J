package io.github.syttz.ozon4j.model.analyticsapi;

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
public class V1AnalyticsTurnoverStocksRequest {

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 答案中被遗漏的元素数量.例如,如果是{@code offset = 10},答案将从找到的第11个元素开始.
     */
    @JsonProperty("offset")
    private Integer offset;

    /**
     * 在Ozon系统中的商品标识符
     */
    @JsonProperty("sku")
    private List<Long> sku;
}
