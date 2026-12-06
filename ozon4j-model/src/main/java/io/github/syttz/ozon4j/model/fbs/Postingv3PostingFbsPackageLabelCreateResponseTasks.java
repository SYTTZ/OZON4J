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
public class Postingv3PostingFbsPackageLabelCreateResponseTasks {

    /**
     * 任务标识符. 通过 [/v2/posting/fbs/package-label/get]#operation/PostingFbsPackageLabelGet获取标签文件.
     */
    @JsonProperty("task_id")
    private Long taskId;

    /**
     * 任务类型: - 简单标签的{@code big_label} ; - 小标签的{@code small_label}.
     */
    @JsonProperty("task_type")
    private String taskType;
}
