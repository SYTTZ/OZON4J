package io.github.syttz.ozon4j.model.digital;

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
public class V1ListPostingCodesRequest {

    @JsonProperty("dir")
    private DirEnum dir;

    @JsonProperty("filter")
    private ListPostingCodesRequestFilter filter;

    /**
     * 答案中的值数: - 最多1000, - 最少1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.例如,如果{@code offset = 10},答案将从第11个元素开始.最大值是20000.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("with")
    private ListPostingCodesRequestWithParams with;
}
