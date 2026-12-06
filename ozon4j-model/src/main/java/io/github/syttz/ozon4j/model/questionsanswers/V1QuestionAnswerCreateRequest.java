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
public class V1QuestionAnswerCreateRequest {

    /**
     * 问题标识符.
     */
    @JsonProperty("question_id")
    private String questionId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 答案文本的容量从2到3000个字符.
     */
    @JsonProperty("text")
    private String text;
}
