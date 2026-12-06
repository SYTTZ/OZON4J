package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 取消申请的状态.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetConditionalCancellationListV2ResponseState {

    /**
     * 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 状态名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("state")
    private V2CancellationStateEnum state;
}
