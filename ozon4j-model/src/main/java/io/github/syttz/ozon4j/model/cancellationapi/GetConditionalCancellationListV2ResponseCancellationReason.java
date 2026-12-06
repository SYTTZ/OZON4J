package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 取消的原因.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetConditionalCancellationListV2ResponseCancellationReason {

    /**
     * 取消的原因的标识.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 取消的原因名称.
     */
    @JsonProperty("name")
    private String name;
}
