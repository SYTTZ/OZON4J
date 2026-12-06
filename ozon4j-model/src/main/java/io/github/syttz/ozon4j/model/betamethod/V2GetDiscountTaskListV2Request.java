package io.github.syttz.ozon4j.model.betamethod;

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
public class V2GetDiscountTaskListV2Request {

    /**
     * 页面上最后值的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 页面上最多的申请数量.
     *
     * 取值范围：最大值 50。
     *
     * 默认值：50
     */
    @JsonProperty("limit")
    private V2GetDiscountTaskListV2RequestLimit limit;

    @JsonProperty("status")
    private V2GetDiscountTaskListV2RequestDiscountTaskStatusEnum status;
}
