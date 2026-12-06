package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 错误的描述.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorHumanTexts {

    /**
     * 错误的属性名称.
     */
    @JsonProperty("attribute_name")
    private String attributeName;

    /**
     * 错误的描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 子系统的错误代码.
     */
    @JsonProperty("hint_code")
    private String hintCode;

    /**
     * 错误的文字.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 哪些参数有错误?
     */
    @JsonProperty("params")
    private List<HumanTextsParam> params;

    /**
     * 简单地描述错误.
     */
    @JsonProperty("short_description")
    private String shortDescription;
}
