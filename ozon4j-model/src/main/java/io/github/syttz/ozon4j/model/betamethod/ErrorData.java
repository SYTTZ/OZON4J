package io.github.syttz.ozon4j.model.betamethod;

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
public class ErrorData {

    /**
     * 代码
     */
    @JsonProperty("code")
    private String code;

    /**
     * 原因是
     */
    @JsonProperty("field")
    private String field;

    /**
     * 文字描述.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("step")
    private Long step;

    /**
     * 错误字段的值.
     */
    @JsonProperty("value")
    private String value;
}
