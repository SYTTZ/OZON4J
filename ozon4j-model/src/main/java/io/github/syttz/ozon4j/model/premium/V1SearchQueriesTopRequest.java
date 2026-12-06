package io.github.syttz.ozon4j.model.premium;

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
public class V1SearchQueriesTopRequest {

    /**
     * 页面上的值数量.
     *
     * 取值范围：最大值 50。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("offset")
    private Long offset;
}
