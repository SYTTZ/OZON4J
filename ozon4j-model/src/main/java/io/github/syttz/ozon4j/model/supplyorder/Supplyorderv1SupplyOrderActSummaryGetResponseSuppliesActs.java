package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActs {

    /**
     * 如果所有的行为都已达成一致，则为 {@code true}
     */
    @JsonProperty("is_agreement_completed")
    private Boolean isAgreementCompleted;

    /**
     * 文件的信息.
     */
    @JsonProperty("supply_acts")
    private List<Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActs> supplyActs;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
