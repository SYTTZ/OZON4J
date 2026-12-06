package io.github.syttz.ozon4j.model.carriageapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Carriagev1CarriageContainerRemoveFromResponse {

    /**
     * 货物位错误.
     */
    @JsonProperty("error_containers")
    private List<Carriagev1CarriageContainerRemoveFromResponseErrorContainers> errorContainers;

    /**
     * 任务标识符.
     */
    @JsonProperty("task_id")
    private Long taskId;
}
