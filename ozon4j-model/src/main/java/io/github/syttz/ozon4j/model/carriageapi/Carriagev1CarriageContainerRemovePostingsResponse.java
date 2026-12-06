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
public class Carriagev1CarriageContainerRemovePostingsResponse {

    /**
     * 发射错误.
     */
    @JsonProperty("error_postings")
    private List<Carriagev1CarriageContainerRemovePostingsResponseErrorPostings> errorPostings;

    /**
     * 任务标识符.
     */
    @JsonProperty("task_id")
    private Long taskId;
}
