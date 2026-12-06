package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 原因是拒绝供货单.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ArchiveDeclineReason {

    /**
     * 供应的原因代码: - {@code DECLINE_REASON_CODE_UNSPECIFIED} 未确定; - {@code CANNOT_CREATE_SUPPLY_ON_TPF} 未能在3PF方面建立供应; - {@code DROP_OFF_POINT_CLOSED} 滴-off点关闭; - {@code CODE_SUPPLY_LOST} 供应丢失; - {@code COURIER_PICK_UP_REJECTED_BY_SELLER} 卖家拒绝通过快递接收供应; - {@code BONDED_DOCUMENTS_REJECTED_BY_WAREHOUSE} 债券文件问题.
     *
     * 默认值：DECLINE_REASON_CODE_UNSPECIFIED
     */
    @JsonProperty("code")
    private V1ArchiveDeclineReasonCode code;

    /**
     * 拒绝的原因.
     */
    @JsonProperty("message")
    private String message;
}
