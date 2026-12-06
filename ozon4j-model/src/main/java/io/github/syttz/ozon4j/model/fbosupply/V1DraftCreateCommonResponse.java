package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1DraftCreateCommonResponse {

    /**
     * 图案标识符. 通过 [/v2/draft/create/info]#operation/DraftCreateInfo来使用.
     */
    @JsonProperty("draft_id")
    private Long draftId;

    /**
     * 错误.
     */
    @JsonProperty("errors")
    private List<DraftCreateCommonResponseError> errors;
}
