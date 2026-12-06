package io.github.syttz.ozon4j.model.rfbsreturns;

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
public class V2ReturnsRfbsFilter {

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 申请状态过: - {@code All} 所有申请. - {@code New} 新. - {@code Delivering} 在路上. - {@code Checkout} 在检查中. - {@code Arbitration} 有争议. - {@code Approved} 已达成一致. - {@code Rejected} 被拒绝.
     */
    @JsonProperty("group_state")
    private List<String> groupState;

    @JsonProperty("created_at")
    private CreatedAt createdAt;
}
