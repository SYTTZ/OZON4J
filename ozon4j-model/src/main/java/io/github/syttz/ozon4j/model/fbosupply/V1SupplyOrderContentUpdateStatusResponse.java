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
public class V1SupplyOrderContentUpdateStatusResponse {

    @JsonProperty("error_details")
    private Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetails errorDetails;

    /**
     * 编辑商品组合中的错误列表: - {@code INVALID_DRAFT_BUNDLE_ID}, {@code SOME_SERVICE_ERROR}  编辑货物时的错误. - {@code HAS_UTD}  编辑系统中的文件未删除. 取消文件在编辑系统中. 编辑组合时, 形成和签署新文件. - {@code ORDER_SKU_LIMIT}  货物数量应小于或等于5000. - {@code SAME_SKU} 货物组合仍然是旧的. - {@code SUPPLY_LOCKED} 在过程中更新货物组合,稍后尝试. - {@code INBOUND_NO_CAPACITY} 在仓库上没有足够的供应空间. - {@code INBOUND_LOCK}, {@code ORDER_LOCKED} 不能编辑货物组合. - {@code SUPPLY_CONTENT_NOT_VALID} 货物组合中有货物,仓库无法接受. 通过 [/v1/supply-order/content/update/validation] (#operation/SupplyOrderContentUpdateValidation) 验证商品组合. - {@code SUPPLY_BELONG_TO_ANOTHER_CONTRACTOR} 供应申请不属于您的法人. - {@code SUPPLY_BELONG_TO_ANOTHER_COMPANY} 供应申请不属于您的办公室. - {@code INCORRECT_SUPPLY_STATE} 不能改变供应状态. - {@code INCORRECT_SUPPLY_SOURCE} 不能改变供应与这个数据来源. - {@code INCORRECT_STORAGE_WAREHOUSE} 不能改变供应,因为这个存储库. - {@code NO_SUPPLY_PRODUCT_BUNDLE_ID} 没有供应的商品组成的标识符. - {@code INVALID_VOLUME} 不正确的供应量. - {@code SUPPLY_IS_VIRTUAL} 不能编辑虚拟供应. - {@code DEADLINE} 不能改变供应时间表前一个小时. - {@code INACTIVE_CONTRACT} 不能编辑已过的合同. - {@code QUANTITY_OUT_OF_RANGE_BOTTOM} 每件商品的复印件数量必须超过0. - {@code QUANTITY_OUT_OF_RANGE_UPPER} 每件商品的复印件数量必须小于或等于1,000,000. - {@code EMPTY_CONTENT} 我们不能接受空货,添加商品. - {@code MINIMUM_VOLUME_IN_LITRES_INVALID} 货物量在供应最小.
     */
    @JsonProperty("errors")
    private List<V1SupplyOrderContentUpdateStatusResponseErrorEnum> errors;

    /**
     * 供应新商品组合的标识符.
     */
    @JsonProperty("new_bundle_id")
    private String newBundleId;

    @JsonProperty("status")
    private SupplyOrderContentUpdateStatusResponseStatusEnum status;
}
