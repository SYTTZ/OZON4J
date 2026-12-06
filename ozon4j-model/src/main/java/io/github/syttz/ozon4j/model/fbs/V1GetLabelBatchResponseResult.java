package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetLabelBatchResponseResult {

    /**
     * 这是错误代码.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 链接到一个标签文件.
     */
    @JsonProperty("file_url")
    private String fileUrl;

    /**
     * 印有标签的数量.
     */
    @JsonProperty("printed_postings_count")
    private Integer printedPostingsCount;

    /**
     * 标签形成状态: - {@code pending}  排队任务. - {@code in_progress}  形成. - {@code completed}  标签的文件准备好. - {@code error}  文件创建时错误.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 关于错误导致标签无法打印的信息.
     */
    @JsonProperty("unprinted_postings")
    private List<ResultUnprintedPosting> unprintedPostings;

    /**
     * 印制不出来的标签数量.
     */
    @JsonProperty("unprinted_postings_count")
    private Integer unprintedPostingsCount;
}
