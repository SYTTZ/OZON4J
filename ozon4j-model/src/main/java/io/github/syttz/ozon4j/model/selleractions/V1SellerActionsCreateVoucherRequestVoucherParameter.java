package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 广告代码设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SellerActionsCreateVoucherRequestVoucherParameter {

    /**
     * 广告代码数量.
     */
    @JsonProperty("count_codes")
    private Long countCodes;

    /**
     * 如果开放式的促销码，则为 {@code true}
     */
    @JsonProperty("is_private")
    private Boolean isPrivate;

    @JsonProperty("type")
    private V1SellerActionsCreateVoucherRequestVoucherParameterTypeEnum type;
}
