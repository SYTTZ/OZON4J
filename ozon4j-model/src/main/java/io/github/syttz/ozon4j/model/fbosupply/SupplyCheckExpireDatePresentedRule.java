package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品使用期限的规定.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckExpireDatePresentedRule {

    /**
     * 适用期限的 SKU 号码.
     */
    @JsonProperty("count_sku_with_expiration")
    private Integer countSkuWithExpiration;

    /**
     * 适用期限必须的 SKU 数量
     */
    @JsonProperty("count_sku_with_expiration_filled")
    private Integer countSkuWithExpirationFilled;

    /**
     * 如果规则适用于当前的供应，则为 {@code true}
     */
    @JsonProperty("is_applicable")
    private Boolean isApplicable;

    /**
     * 如果规则是必须的当前供应，则为 {@code true}
     */
    @JsonProperty("is_required")
    private Boolean isRequired;

    /**
     * 如果适用期限正确表示，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
