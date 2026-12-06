package io.github.syttz.ozon4j.model.sellerrating;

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
public class V1ListFBSRatingIndexPostingsV1Request {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private ListFBSRatingIndexPostingsV1RequestFilter filter;

    /**
     * 答案中的数值.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;
}
