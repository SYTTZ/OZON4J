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
public class Financev1GetFinanceAccrualByDayResponse {

    /**
     * 收费清单.
     */
    @JsonProperty("accruals")
    private List<Financev1GetFinanceAccrualByDayResponseAccrual> accruals;

    /**
     * 页面上最后值的标识符. 标识符的使用寿命为15分钟. 如果设置空,则不再计算.
     */
    @JsonProperty("last_id")
    private String lastId;
}
