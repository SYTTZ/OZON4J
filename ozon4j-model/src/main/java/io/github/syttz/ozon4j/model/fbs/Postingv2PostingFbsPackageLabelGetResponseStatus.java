package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 任务状态.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv2PostingFbsPackageLabelGetResponseStatus {

    /**
     * 标签形成状态: - {@code pending}  排队中的任务; - {@code in_progress}  形成; - {@code completed}  标签的文件已经准备好; - {@code error}  文件创建时错误.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 标签被要求的发货量
     */
    @JsonProperty("postings_count")
    private Integer postingsCount;

    /**
     * 发送量,以生成标签.
     */
    @JsonProperty("printed_postings_count")
    private Integer printedPostingsCount;

    /**
     * 关于错误导致标签无法生成的信息.
     */
    @JsonProperty("unprinted_postings")
    private List<Postingv2PostingFbsPackageLabelGetResponseStatusUnprintedPostings> unprintedPostings;
}
