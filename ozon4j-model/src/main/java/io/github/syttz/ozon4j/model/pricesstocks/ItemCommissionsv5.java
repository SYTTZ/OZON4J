package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于委员会信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemCommissionsv5 {

    /**
     * 现在,我们要走最后一英里.
     */
    @JsonProperty("fbo_deliv_to_customer_amount")
    private Double fboDelivToCustomerAmount;

    /**
     * 马路到 (FBO)
     */
    @JsonProperty("fbo_direct_flow_trans_max_amount")
    private Double fboDirectFlowTransMaxAmount;

    /**
     * 马达公路来自 (FBO).
     */
    @JsonProperty("fbo_direct_flow_trans_min_amount")
    private Double fboDirectFlowTransMinAmount;

    /**
     * 退款和取消委员会 (FBO).
     */
    @JsonProperty("fbo_return_flow_amount")
    private Double fboReturnFlowAmount;

    /**
     * 现在,我们要走最后一英里.
     */
    @JsonProperty("fbs_deliv_to_customer_amount")
    private Double fbsDelivToCustomerAmount;

    /**
     * 马达公路到 (FBS).
     */
    @JsonProperty("fbs_direct_flow_trans_max_amount")
    private Double fbsDirectFlowTransMaxAmount;

    /**
     * 马格斯特拉尔大学 (FBS)
     */
    @JsonProperty("fbs_direct_flow_trans_min_amount")
    private Double fbsDirectFlowTransMinAmount;

    /**
     * 货物处理最高佣金 (FBS).
     */
    @JsonProperty("fbs_first_mile_max_amount")
    private Double fbsFirstMileMaxAmount;

    /**
     * 货物处理最低佣金 (FBS).
     */
    @JsonProperty("fbs_first_mile_min_amount")
    private Double fbsFirstMileMinAmount;

    /**
     * 返回和取消,处理发货的佣金 (FBS).
     */
    @JsonProperty("fbs_return_flow_amount")
    private Double fbsReturnFlowAmount;

    /**
     * 销售佣金的百分比 (FBO).
     */
    @JsonProperty("sales_percent_fbo")
    private Double salesPercentFbo;

    /**
     * 销售佣金的百分比 (FBP).
     */
    @JsonProperty("sales_percent_fbp")
    private Double salesPercentFbp;

    /**
     * 销售佣金的百分比 (FBS).
     */
    @JsonProperty("sales_percent_fbs")
    private Double salesPercentFbs;

    /**
     * 销售佣金百分比 (rFBS).
     */
    @JsonProperty("sales_percent_rfbs")
    private Double salesPercentRfbs;
}
