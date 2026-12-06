package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetConditionalCancellationListV2RequestFilters {

    /**
     * 取消的发起人: - {@code SELLER} 卖家, - {@code CLIENT} 买家, - {@code OZON}  Ozon, - {@code SYSTEM} 系统, - {@code DELIVERY} 送货服务.
     */
    @JsonProperty("cancellation_initiator")
    private List<V2CancellationInitiatorEnum> cancellationInitiator;

    /**
     * 通过发货单号来选.
     */
    @JsonProperty("posting_number")
    private List<String> postingNumber;

    /**
     * 选取消申请的状态: - {@code ALL} 任何状态的申请, - {@code ON_APPROVAL} 正在审议的申请, - {@code APPROVED} 确认的申请, - {@code REJECTED} 被拒绝的申请.
     */
    @JsonProperty("state")
    private V2CancellationStateEnumFilters state;
}
