package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsProductsCandidatesRequest {

    /**
     * 查看该参数的值,使用 [/v1/seller-actions/list]
     */
    @JsonProperty("action_id")
    private Long actionId;

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private Long cursor;

    /**
     * 答案中最多的元素.
     *
     * 取值范围：最小值 1，最大值 100。
     *
     * 默认值：100
     */
    @JsonProperty("limit")
    private Long limit;
}
