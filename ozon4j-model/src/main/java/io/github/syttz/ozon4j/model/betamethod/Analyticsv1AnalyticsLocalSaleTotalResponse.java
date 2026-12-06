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
public class Analyticsv1AnalyticsLocalSaleTotalResponse {

    /**
     * 根据FBO的销售额.
     */
    @JsonProperty("fbo_quantity")
    private Long fboQuantity;

    @JsonProperty("local_data")
    private Analyticsv1AnalyticsLocalSaleTotalResponseLocalData localData;

    @JsonProperty("overpayment")
    private Analyticsv1AnalyticsLocalSaleTotalResponseOverpayment overpayment;

    /**
     * 商品价格最高.
     */
    @JsonProperty("overpayment_items")
    private List<Analyticsv1AnalyticsLocalSaleTotalResponseOverpaymentItem> overpaymentItems;

    /**
     * 后勤费用过剩的原因.
     */
    @JsonProperty("overpayment_reasons")
    private List<Analyticsv1AnalyticsLocalSaleTotalResponseOverpaymentReason> overpaymentReasons;
}
