package io.github.syttz.ozon4j.model.cancellationapi;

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
public class V2GetConditionalCancellationListV2Response {

    /**
     * 申请计数器,具有{@code ON_APPROVAL}身份.
     */
    @JsonProperty("counter")
    private Long counter;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 关于取消申请的信息.
     */
    @JsonProperty("result")
    private List<GetConditionalCancellationListV2ResponseResult> result;
}
