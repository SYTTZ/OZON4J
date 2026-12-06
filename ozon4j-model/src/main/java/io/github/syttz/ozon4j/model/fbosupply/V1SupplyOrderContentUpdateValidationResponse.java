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
public class V1SupplyOrderContentUpdateValidationResponse {

    /**
     * 错误: - {@code UNSPECIFIED} 未确定. - {@code UNKNOWN} 未知类型. - {@code INCORRECT_SUPPLY_STATE} 不能在这个状态下改变供应. - {@code DEADLINE} 不能在时间段前一个小时改变供应. - {@code UTD_IS_UPLOADED} 在编辑系统中的文件没有删除. 取消在编辑系统中的文件. - {@code CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS} 在这个个人柜台中不能改变供应. - {@code SUPPLY_IS_VIRTUAL} 不能编辑虚拟供应. - {@code SUPPLY_DOES_NOT_BELONG_TO_COMPANY} 供应申请不属于你的柜台. - {@code ASSORTMENT_REJECTION_REASON_CORRUPTED_ASSORTMENT} 未能添加商品到申请中. 再试一次. - {@code ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_ANY_FEACN}, {@code ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_SELLER_FEACN} 商品没有欧盟经济体的通讯号码. - {@code ASSORTMENT_REJECTION_REASON_TRACEABLE_SKU_HAS_NO_GTIN_BARCODE} 商品没有GTIN条纹码. - 没有显示统一测量单位中的商品数量.
     *
     * 默认值：UNSPECIFIED
     */
    @JsonProperty("editing_errors")
    private List<SupplyOrderContentUpdateValidationResponseEditingErrorEnum> editingErrors;

    @JsonProperty("validated_assortment")
    private SupplyOrderContentUpdateValidationResponseValidatedAssortment validatedAssortment;
}
