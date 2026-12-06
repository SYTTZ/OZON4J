package io.github.syttz.ozon4j.model.deliveryfbpdraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 拒绝的原因.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbpDraftGetResponseDeclineReason {

    /**
     * 错误的 SKU 标识符.
     */
    @JsonProperty("failed_sku_ids")
    private List<Long> failedSkuIds;

    /**
     * 拒绝的文字.
     */
    @JsonProperty("message")
    private String message;
}
