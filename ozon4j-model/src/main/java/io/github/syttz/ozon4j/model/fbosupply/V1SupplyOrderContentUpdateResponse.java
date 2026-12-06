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
public class V1SupplyOrderContentUpdateResponse {

    /**
     * 编辑商品组件中的错误: - {@code INVALID_DRAFT_BUNDLE_ID}, {@code SOME_SERVICE_ERROR}, {@code ORDER_IS_NOT_FOUND}, {@code SUPPLY_IS_NOT_FOUND}, {@code SUPPLY_DOES_NOT_BELONGS_TO_ORDER}  编辑货物时的错误. - {@code HAS_UTD}, {@code UTD_IS_UPLOADED}  编辑系统中的文件未删除. 取消文件在编辑系统中.编辑组件时, 形成和签署新的文件. - {@code ORDER_SKU_LIMIT}  货物数量应小于或等于5000. - {@code SAME_SKU} 供应的商品组成仍然是旧的. - {@code SUPPLY_LOCKED} 在过程中更新商品组成,稍后尝试. - {@code INBOUND_NO_CAPACITY} 在仓库上没有足够的供应空间. - {@code INBOUND_LOCK}, {@code ORDER_LOCKED}, {@code STORAGE_WAREHOUSE_IS_NOT_WMS} 不能编辑商品组成. - {@code SUPPLY_CONTENT_NOT_VALID} 在供应的组成中有货物,仓库无法接受.  - {@code NO_SUPPLY_PRODUCT_BUNDLE_ID} 没有卖家品组合的标识符. - {@code INVALID_VOLUME} 不正确的供应量. - {@code SUPPLY_IS_VIRTUAL} 不能编辑虚拟的供应. - {@code DEADLINE} 不能在时间段前一个小时改变供应. - {@code INACTIVE_CONTRACT} 不能编辑已过的合同的供应组合. - {@code QUANTITY_OUT_OF_RANGE_BOTTOM} 每件产品的复印件数量必须超过0. - {@code QUANTITY_OUT_OF_RANGE_UPPER} 每件商品的数量必须小于或等于1,000,000. - {@code EMPTY_CONTENT} 我们不能接受空货,添加商品. - {@code CONTRACT_IS_NOT_FOUND}, {@code CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS} 在这个个人柜台中不能改变出货. - {@code MINIMUM_VOLUME_IN_LITRES_INVALID} 出货量低于最低.
     */
    @JsonProperty("errors")
    private List<V1SupplyOrderContentUpdateResponseErrorEnum> errors;

    /**
     * 操作标识符.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
