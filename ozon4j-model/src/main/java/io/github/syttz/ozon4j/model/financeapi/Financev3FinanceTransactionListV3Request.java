package io.github.syttz.ozon4j.model.financeapi;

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
public class Financev3FinanceTransactionListV3Request {

    @JsonProperty("filter")
    private FinanceTransactionListV3RequestFilter filter;

    /**
     * 查询中返回的页面号码.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 页面上的元素数量.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("page_size")
    private Long pageSize;
}
