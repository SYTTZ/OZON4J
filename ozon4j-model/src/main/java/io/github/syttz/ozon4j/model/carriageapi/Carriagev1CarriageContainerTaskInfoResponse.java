package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerTaskInfoResponse {

    /**
     * 错误的文字.
     */
    @JsonProperty("error_message")
    private String errorMessage;

    /**
     * 任务执行状态: - {@code pending} 在等待中; - {@code in_progress} 在进程中; - {@code completed} 已完成; - {@code failed} 在执行中错误;
     */
    @JsonProperty("status")
    private String status;
}
