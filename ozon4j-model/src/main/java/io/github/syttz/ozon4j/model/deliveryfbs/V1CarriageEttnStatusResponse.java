package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1CarriageEttnStatusResponse {

    /**
     * 检测到的电子货物中错误.
     */
    @JsonProperty("errors")
    private List<String> errors;

    /**
     * 在可追踪的发货中电子TTN检查状态: - {@code NOT_UPLOADED} 未加载; - {@code PROCESSING} 在检查过程中; - {@code SUCCESS} 已检查; - {@code FAILED} 错误.
     */
    @JsonProperty("status")
    private V1CarriageEttnStatusResponseStatus status;
}
