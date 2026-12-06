package io.github.syttz.ozon4j.model.promos;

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
public class Actionsv2ActionsCandidatesRequest {

    /**
     * 通过 [/v1/actions]#operation/Promos来获取.
     */
    @JsonProperty("action_id")
    private Long actionId;

    /**
     * 在页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;
}
