package io.github.syttz.ozon4j.model.rfbsreturns;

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
public class V1ReturnsRfbsActionSetRequest {

    /**
     * 卖家的评论. 对于{@code id: -1}和{@code id: -10}来说是必须的.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 补偿金是必须的.
     */
    @JsonProperty("compensation_amount")
    private Double compensationAmount;

    /**
     * 通过 [/v2/returns/rfbs/get] 获取可用的 {@code returns.available_actions} 操作.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 取消原因的标识符. 必须用于{@code id: -1}和{@code id: -10}. 通过 [/v2/returns/rfbs/get] (#operation/RFBSReturnsAPI_ReturnsRfbsGetV2) 获取取取消{@code returns.rejection_reason}的可能原因.
     */
    @JsonProperty("rejection_reason_id")
    private Integer rejectionReasonId;

    /**
     * 收取收费的金额. 负值等于{@code 0}.
     */
    @JsonProperty("return_for_back_way")
    private Double returnForBackWay;

    /**
     * 退款申请的标识符.
     */
    @JsonProperty("return_id")
    private Long returnId;
}
