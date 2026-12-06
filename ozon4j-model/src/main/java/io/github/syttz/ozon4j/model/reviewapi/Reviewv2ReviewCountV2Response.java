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
public class Reviewv2ReviewCountV2Response {

    /**
     * 更多的评论.
     */
    @JsonProperty("new")
    private Integer new_;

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
     * 查看回复的数量.
     */
    @JsonProperty("viewed")
    private Integer viewed;
}
