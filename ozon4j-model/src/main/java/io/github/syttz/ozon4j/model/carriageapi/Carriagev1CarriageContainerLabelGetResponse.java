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
public class Carriagev1CarriageContainerLabelGetResponse {

    @JsonProperty("content")
    private Carriagev1CarriageContainerLabelGetResponseContent content;

    /**
     * 货物位置错误,无法形成标签.
     */
    @JsonProperty("error_containers")
    private List<Carriagev1CarriageContainerLabelGetResponseErrorContainers> errorContainers;
}
