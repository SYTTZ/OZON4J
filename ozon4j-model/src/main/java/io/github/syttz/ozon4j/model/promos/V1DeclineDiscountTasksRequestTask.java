package io.github.syttz.ozon4j.model.promos;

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
public class V1DeclineDiscountTasksRequestTask {

    /**
     * 申请的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 卖家对申请的评论.
     */
    @JsonProperty("seller_comment")
    private String sellerComment;
}
