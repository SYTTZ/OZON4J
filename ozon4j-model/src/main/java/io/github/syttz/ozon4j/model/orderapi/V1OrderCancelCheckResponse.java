package io.github.syttz.ozon4j.model.orderapi;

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
public class V1OrderCancelCheckResponse {

    /**
     * 如果您可以取消订单，则为 {@code true}
     */
    @JsonProperty("cancellable")
    private Boolean cancellable;

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 团队的发射.
     */
    @JsonProperty("posting_groups")
    private List<OrderCancelCheckResponsePostingGroup> postingGroups;

    /**
     * 关于取消出货的可能性的信息.
     */
    @JsonProperty("postings")
    private List<OrderCancelCheckResponsePosting> postings;
}
