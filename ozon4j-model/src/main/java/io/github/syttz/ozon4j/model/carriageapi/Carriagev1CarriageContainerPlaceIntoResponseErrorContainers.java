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
public class Carriagev1CarriageContainerPlaceIntoResponseErrorContainers {

    /**
     * 货物位置标识符.
     */
    @JsonProperty("container_id")
    private Long containerId;

    /**
     * 错误的文字.
     */
    @JsonProperty("error_message")
    private String errorMessage;
}
