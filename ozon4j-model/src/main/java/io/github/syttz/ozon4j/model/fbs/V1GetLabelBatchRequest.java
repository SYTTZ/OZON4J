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
public class V1GetLabelBatchRequest {

    /**
     * 答案方法的标签组建任务号码 [/v1/posting/fbs/package-label/create](#operation/PostingAPI_CreateLabelBatch).
     */
    @JsonProperty("task_id")
    private Long taskId;
}
