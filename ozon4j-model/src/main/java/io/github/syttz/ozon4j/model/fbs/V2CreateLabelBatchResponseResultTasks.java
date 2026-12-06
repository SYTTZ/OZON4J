package io.github.syttz.ozon4j.model.fbs;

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
public class V2CreateLabelBatchResponseResultTasks {

    /**
     * 根据标签类型,请输入值到 [/v1/posting/fbs/package-label/get](#operation/PostingAPI_GetLabelBatch).
     */
    @JsonProperty("task_id")
    private Long taskId;

    /**
     * 标签形成任务类型: - 简单标签的{@code big_label}, - 小标签的{@code small_label}.
     */
    @JsonProperty("task_type")
    private String taskType;
}
