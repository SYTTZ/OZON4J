package io.github.syttz.ozon4j.model.draftdirect;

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
public class V1FbpDraftDirectProductValidateResponse {

    /**
     * 证实的商品.
     */
    @JsonProperty("approved_items")
    private List<V1FbpDraftDirectProductValidateResponseApprovedItem> approvedItems;

    /**
     * 如果建立了有效的商品列表，则为 {@code true}
     */
    @JsonProperty("bundle_generated")
    private Boolean bundleGenerated;

    /**
     * 商品的认证清单的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 曲的商品.
     */
    @JsonProperty("rejected_items")
    private List<V1FbpDraftDirectProductValidateResponseRejectedItem> rejectedItems;
}
