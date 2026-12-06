package io.github.syttz.ozon4j.model.fbosupply;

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
public class V2DraftSupplyCreateStatusRequest {

    /**
     * 选项标识符. 通过 [/v2/draft/supply/create]#operation/DraftSupplyCreate 来获取参数值.
     */
    @JsonProperty("draft_id")
    private Long draftId;
}
