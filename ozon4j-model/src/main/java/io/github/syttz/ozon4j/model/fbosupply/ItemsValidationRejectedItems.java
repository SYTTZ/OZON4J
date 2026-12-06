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
public class ItemsValidationRejectedItems {

    /**
     * 偏离原因: - {@code UNSPECIFIED} 未确定; - {@code OUT_OF_ASSORTMENT} 商品不属于品种; - {@code INVALID} 不合法的商品; - {@code INCOMPATIBLE_WAREHOUSE} 商品不能在选定的仓库中放置; - {@code EMPTY_BARCODE} 没有条纹码; - {@code EMPTY_PS_ATTRIBUTE} 没有商品的强制属性; - {@code MULTIPLICITY} 货物数量不乘以批量出售; - {@code NO_PRICE} 没有价格; - {@code INVALID_ITEM_COUNT_MAX} 商品数量超过最大; - {@code INVALID_ITEM_COUNT_ZERO} 商品数量等于零; - {@code SKU_REJECTED_BY_ACCEPTANCE_RESTRICTIONS} 由于接收限制而商品被拒绝; - {@code SKU_WITH_ETTN_REQUIRED_TAG_NOT_ALLOWED} 品牌的商品未被允许; - {@code SKU_WITHOUT_ETTN_REQUIRED_TAG_NOT_ALLOWED} 没有 {@code is_ettn_required}的商品未被允许; - {@code SKU_WITH_TRACEABLE_TAG_NOT_ALLOWED} 跟踪标签的商品未被允许; - {@code SKU_IS_RESTRICTED} 商品未被允许接收; - {@code EMPTY_CLUSTER} 没有集群; - {@code SKU_WITH_UTD_REQUIRED_TAG_NOT_ALLOWED}  UTD 标签的商品未被允许; - {@code CORRUPTED_ASSORTMENT} 未能将商品添加到申请中; - {@code STORAGE_BELARUS_SKU_HAS_NO_ANY_FEACN}  对于在白俄罗斯存储的商品没有电子商务网格码; - {@code STORAGE_BELARUS_SKU_HAS_NO_SELLER_FEACN} 对于在白俄罗斯存储的商品没有卖家的电子商务网格码; - {@code TRACEABLE_SKU_HAS_NO_GTIN_BARCODE}  对商品没有GTIN的条纹码; - {@code TRACEABLE_SKU_HAS_NO_MEASUREMENT_UNIT_QUANTITY}  对商品没有单元中所示数量; - {@code SKU_HAS_INVALID_HS_CODE}  对商品没有不正确的HS-码; - {@code SKU_HAS_STORAGE_COUNTRY_RESTRICTIONS} 货物有储存国限制; - {@code UNDEFINED} 未知错误.
     */
    @JsonProperty("reasons")
    private List<RejectedItemsReasonEnum> reasons;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
