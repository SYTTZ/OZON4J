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
public class V1QuestionAnswerCreateDefault {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private Integer code;

    /**
     * 更多关于错误的信息.
     */
    @JsonProperty("details")
    private String details;

    /**
     * 错误的描述.
     */
    @JsonProperty("message")
    private String message;
}
