package io.github.syttz.ozon4j.model.questionsanswers;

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
public class V1QuestionCountResponse {

    /**
     * 只是问一个问题.
     */
    @JsonProperty("all")
    private Long all;

    /**
     * 更多问题.
     */
    @JsonProperty("new")
    private Long new_;

    /**
     * 问题是处理的.
     */
    @JsonProperty("processed")
    private Long processed;

    /**
     * 没有问题.
     */
    @JsonProperty("unprocessed")
    private Long unprocessed;

    /**
     * 查看的问题.
     */
    @JsonProperty("viewed")
    private Long viewed;
}
