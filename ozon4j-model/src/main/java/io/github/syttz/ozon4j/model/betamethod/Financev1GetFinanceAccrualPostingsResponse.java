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
public class Financev1GetFinanceAccrualPostingsResponse {

    /**
     * 发送费用清单.
     */
    @JsonProperty("posting_accruals")
    private List<Financev1GetFinanceAccrualPostingsResponsePostingAccruals> postingAccruals;
}
