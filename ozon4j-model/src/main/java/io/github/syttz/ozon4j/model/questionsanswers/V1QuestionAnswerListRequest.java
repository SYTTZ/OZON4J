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
public class V1QuestionAnswerListRequest {

    /**
     * 如果是第一个,则将字段空置. 给下列字符输入前一个字符中的{@code last_id}.
     */
    @JsonProperty("last_id")
    private Object lastId;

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
}
