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
public class Carriagev1CarriageContainerTaskInfoRequest {

    /**
     * 答案是&amp;lt;a href="#operation/CarriageContainerFill"&amp;gt;/v1/carriage/container/fill&amp;lt;/a&amp;gt;或&amp;lt;a href="#operation/CarriageContainerApprove"&amp;gt;/v1/carriage/container/approve&amp;lt;/a&amp;gt;.
     */
    @JsonProperty("task_id")
    private Long taskId;
}
