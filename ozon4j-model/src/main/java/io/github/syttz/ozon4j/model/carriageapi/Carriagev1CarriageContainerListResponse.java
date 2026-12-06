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
public class Carriagev1CarriageContainerListResponse {

    /**
     * 关于货物位置的信息.
     */
    @JsonProperty("containers")
    private List<Carriagev1CarriageContainerListResponseContainers> containers;

    /**
     * 如果设置空,则数据就没有了.
     */
    @JsonProperty("cursor")
    private String cursor;
}
