package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 申请和退款情况.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2ReturnsRfbsListV2ResponseState {

    /**
     * 根据所使用的过器申请状态.
     */
    @JsonProperty("group_state")
    private String groupState;

    /**
     * 现金回报的状态.
     */
    @JsonProperty("money_return_state_name")
    private String moneyReturnStateName;

    /**
     * 申请情况.
     */
    @JsonProperty("state")
    private String state;

    /**
     * 申请身份名称是俄语.
     */
    @JsonProperty("state_name")
    private String stateName;
}
