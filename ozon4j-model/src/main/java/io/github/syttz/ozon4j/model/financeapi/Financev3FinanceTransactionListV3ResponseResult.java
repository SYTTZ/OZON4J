package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev3FinanceTransactionListV3ResponseResult {

    /**
     * 关于操作的信息.
     */
    @JsonProperty("operations")
    private List<FinanceTransactionListV3ResponseOperation> operations;

    /**
     * 如果是0,页面就没有了.
     */
    @JsonProperty("page_count")
    private Long pageCount;

    /**
     * 如果是0,则不再有交易.
     */
    @JsonProperty("row_count")
    private Long rowCount;
}
