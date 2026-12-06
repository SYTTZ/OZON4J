package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V2PostingFBSActListRequest {

    @JsonProperty("filter")
    private V2PostingFBSActListFilter filter;

    /**
     * 答案的最大数量.
     *
     * 取值范围：最大值 50。
     */
    @JsonProperty("limit")
    private Long limit;
}
