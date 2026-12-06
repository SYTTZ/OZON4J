package io.github.syttz.ozon4j.model.returnsapi;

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
public class V1GetReturnsListRequest {

    @JsonProperty("filter")
    private GetReturnsListRequestFilter filter;

    /**
     * 返回的数量. 最多值 500.
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 查看最新的回报标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;
}
