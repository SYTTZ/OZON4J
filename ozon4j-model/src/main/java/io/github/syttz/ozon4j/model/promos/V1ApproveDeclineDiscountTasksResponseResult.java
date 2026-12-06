package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ApproveDeclineDiscountTasksResponseResult {

    /**
     * 申请时出现错误.
     */
    @JsonProperty("fail_details")
    private List<ApproveDeclineDiscountTasksResponseFailDetail> failDetails;

    /**
     * 申请人数,成功改变身份.
     */
    @JsonProperty("success_count")
    private Integer successCount;

    /**
     * 申请人数,未能更改身份.
     */
    @JsonProperty("fail_count")
    private Integer failCount;
}
