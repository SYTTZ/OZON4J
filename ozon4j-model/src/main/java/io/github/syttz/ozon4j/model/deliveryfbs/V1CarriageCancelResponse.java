package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1CarriageCancelResponse {

    /**
     * 错误的描述.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 运输状态.
     */
    @JsonProperty("carriage_status")
    private String carriageStatus;
}
