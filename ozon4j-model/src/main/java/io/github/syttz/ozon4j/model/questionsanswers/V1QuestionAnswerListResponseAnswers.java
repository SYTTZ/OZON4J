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
public class V1QuestionAnswerListResponseAnswers {

    /**
     * 答案的作者.
     */
    @JsonProperty("author_name")
    private String authorName;

    /**
     * 答案的标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 答案的发布日期.
     */
    @JsonProperty("published_at")
    private String publishedAt;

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

    @JsonProperty("status_publication")
    private Questionv1QuestionAnswerListResponseAnswerStatusPublicationEnum statusPublication;

    /**
     * 答案的文字.
     */
    @JsonProperty("text")
    private String text;
}
