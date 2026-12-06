package io.github.syttz.ozon4j.model.productapi;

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
public class V1ItemError {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 技术描述错误.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 产品的状态,错误发生.
     */
    @JsonProperty("state")
    private String state;

    /**
     * 错误的程度.
     */
    @JsonProperty("level")
    private String level;

    /**
     * 错误的描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 错误的场地.
     */
    @JsonProperty("field")
    private String field;

    /**
     * 错误的属性.
     */
    @JsonProperty("attribute_id")
    private Long attributeId;

    /**
     * 错误的属性名称.
     */
    @JsonProperty("attribute_name")
    private String attributeName;
}
