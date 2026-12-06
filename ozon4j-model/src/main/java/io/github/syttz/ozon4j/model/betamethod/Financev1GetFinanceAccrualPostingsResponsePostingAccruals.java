package io.github.syttz.ozon4j.model.betamethod;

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
public class Financev1GetFinanceAccrualPostingsResponsePostingAccruals {

    /**
     * 清单的计算.
     */
    @JsonProperty("accruals")
    private List<Financev1GetFinanceAccrualPostingsResponsePostingAccrualsAccrual> accruals;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
