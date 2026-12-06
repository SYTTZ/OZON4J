package io.github.syttz.ozon4j.model.receipt;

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
public class V1ReceiptsSellerListRequest {

    /**
     * 需要错过的页面数量.
     *
     * 默认值：0
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 页面上的元素数量.
     *
     * 取值范围：最大值 100。
     *
     * 默认值：100
     */
    @JsonProperty("page_size")
    private Long pageSize;

    /**
     * 通过发送号码来过.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;
}
