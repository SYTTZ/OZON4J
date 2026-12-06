package io.github.syttz.ozon4j.model.draftpickup;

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
public class V1FbpDraftPickUpRegistrateResponseRegistrationErrorBundleError {

    /**
     * 错误: - {@code BUNDLE_ITEM_ERROR_UNSPECIFIED} 未确定; - {@code OUT_OF_ASSORTMENT} 货物不在供应范围中; - {@code INVALID} 错误状态; - {@code INCOMPATIBLE_WAREHOUSE} 仓库身份标识符; - {@code INVALID_BARCODE} 条纹码未显示; - {@code MULTIPLICITY} 货物数量未加倍包装; - {@code NO_PRICE} 价格未显示; - {@code BANNED} 货物被封锁; - {@code ZERO_QUANTITY} 货物数量不能为0; - {@code QUANTITY_GREATER_THEN_MAX} 超出了一个 SKU 的最大货物数量; - {@code NO_SALES}  商品没有超过60天的销售; - {@code SURPLUS} 货物在仓库上足够90天; - {@code AVAILABILITY_IS_EMPTY} 没有有关货物可用性的信息.
     *
     * 默认值：BUNDLE_ITEM_ERROR_UNSPECIFIED
     */
    @JsonProperty("errors")
    private List<io.github.syttz.ozon4j.model.draftdirect.V1BundleItemErrorEnum> errors;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
