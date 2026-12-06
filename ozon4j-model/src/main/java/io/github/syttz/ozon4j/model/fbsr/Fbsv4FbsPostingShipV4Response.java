package io.github.syttz.ozon4j.model.fbsr;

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
public class Fbsv4FbsPostingShipV4Response {

    /**
     * 更多关于发货信息.
     */
    @JsonProperty("additional_data")
    private List<FbsPostingShipV4ResponseShipAdditionalData> additionalData;

    /**
     * 收到的结果.
     */
    @JsonProperty("result")
    private List<String> result;
}
