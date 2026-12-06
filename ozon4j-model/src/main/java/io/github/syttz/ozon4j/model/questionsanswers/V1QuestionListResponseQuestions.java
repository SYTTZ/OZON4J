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
public class V1QuestionListResponseQuestions {

    /**
     * 答案数量.
     */
    @JsonProperty("answers_count")
    private Long answersCount;

    /**
     * 问题作者的名字.
     */
    @JsonProperty("author_name")
    private String authorName;

    /**
     * 问题标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 链接到商品.
     */
    @JsonProperty("product_url")
    private String productUrl;

    /**
     * 问题发布日期.
     */
    @JsonProperty("published_at")
    private String publishedAt;

    /**
     * 引用一个问题.
     */
    @JsonProperty("question_link")
    private String questionLink;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 问题状态: - {@code NEW} 新, - {@code ALL} 所有问题, - {@code VIEWED} 查看, - {@code PROCESSED} 处理, - {@code UNPROCESSED} 未处理.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 问题内容.
     */
    @JsonProperty("text")
    private String text;
}
