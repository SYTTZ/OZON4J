package io.github.syttz.ozon4j.model.betamethod;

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
public class GetFinanceBalanceV1ResponseService {

    @JsonProperty("amount")
    private V1GetFinanceBalanceV1ResponseServicesMoney amount;

    /**
     * 系统名称.
     */
    @JsonProperty("name")
    private String name;
}
