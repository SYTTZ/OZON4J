package io.github.syttz.ozon4j.model.reviewapi;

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
public class V1ReviewCountResponse {

    /**
     * 处理的回复数量.
     */
    @JsonProperty("processed")
    private Integer processed;

    /**
     * 总数是所有回复.
     */
    @JsonProperty("total")
    private Integer total;

    /**
     * 没有处理的评论.
     */
    @JsonProperty("unprocessed")
    private Integer unprocessed;
}
