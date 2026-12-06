package io.github.syttz.ozon4j.model.draftdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一个错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftDropOffRegistrateResponseRegistrationError {

    /**
     * 商品的验证列表错误.
     */
    @JsonProperty("bundle_errors")
    private List<V1FbpDraftDropOffRegistrateResponseRegistrationErrorBundleError> bundleErrors;

    @JsonProperty("order_error")
    private io.github.syttz.ozon4j.model.draftdirect.V1OrderErrorTypeEnum orderError;
}
