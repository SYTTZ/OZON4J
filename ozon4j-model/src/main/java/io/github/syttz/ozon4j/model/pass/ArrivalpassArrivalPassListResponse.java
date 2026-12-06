package io.github.syttz.ozon4j.model.pass;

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
public class ArrivalpassArrivalPassListResponse {

    /**
     * 运输许可证的清单.
     */
    @JsonProperty("arrival_passes")
    private List<ArrivalpassArrivalPassListResponseArrivalPass> arrivalPasses;

    /**
     * 如果这个参数空,则数据就没有了.
     */
    @JsonProperty("cursor")
    private String cursor;
}
