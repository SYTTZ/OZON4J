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
public class GetProductInfoListResponseError {

    /**
     * 标识符.
     */
    @JsonProperty("attribute_id")
    private Long attributeId;

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误的字段.
     */
    @JsonProperty("field")
    private String field;

    @JsonProperty("level")
    private ErrorErrorLevel level;

    /**
     * 商品的状态,错误发生.
     */
    @JsonProperty("state")
    private String state;

    @JsonProperty("texts")
    private ErrorHumanTexts texts;
}
