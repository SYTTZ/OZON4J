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
public class V2DraftCreateInfoRequest {

    /**
     * 设计的方法是 [/v1/draft/crossdock/create] (#operation/DraftCrossdockCreate), [/v1/draft/direct/create] (#operation/DraftDirectCreate) 或 [/v1/draft/multi-cluster/create] (#operation/DraftMultiClusterCreate).
     */
    @JsonProperty("draft_id")
    private Long draftId;
}
