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
public class V1GetDiscountTaskListRequest {

    @JsonProperty("status")
    private V1DiscountTaskStatus status;

    /**
     * 页面,需要下载优惠申请名单.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 页面上最多的申请数量.
     */
    @JsonProperty("limit")
    private Long limit;
}
