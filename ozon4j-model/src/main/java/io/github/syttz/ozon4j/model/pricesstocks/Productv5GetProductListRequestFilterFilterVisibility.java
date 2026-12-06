package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品可视性过器: - {@code ALL} 除档案外的所有商品; - {@code VISIBLE}  商品,可见于买家; - {@code INVISIBLE} 商品,可见于买家; - {@code EMPTY_STOCK} 商品,未显示存在; - {@code NOT_MODERATED} 商品,未经过调节; - {@code MODERATED} 商品,未经过调节; - {@code DISABLED} 商品,是买家可以看到的,但无法购买的; - {@code STATE_FAILED} 商品,是错误地创建的; - {@code READY_TO_SUPPLY} 货物,准备供应; - {@code VALIDATION_STATE_PENDING} 商品,是通过预先验证验证人进行的; - {@code VALIDATION_STATE_FAIL} 商品,是没有通过预先验证验证人进行的; - {@code VALIDATION_STATE_SUCCESS} 商品经过验证者在预审的验证; - {@code TO_SUPPLY} 商品准备出售; - {@code IN_SALE} 商品出售; - {@code REMOVED_FROM_SALE} 商品隐藏于买家; - {@code OVERPRICED} 商品价格过高; - {@code CRITICALLY_OVERPRICED} 商品价格过高; - {@code EMPTY_BARCODE} 商品没有条纹码; - {@code BARCODE_EXISTS} 商品条纹码; - {@code QUARANTINE} 在价格变化超过50%后处于隔离状态的商品; - {@code ARCHIVED} 存档中的商品; - {@code OVERPRICED_WITH_STOCK} 销售价格高于竞争对手的商品; - {@code PARTIAL_APPROVED} 销售的商品,没有任何描述; - {@code AUTO_ARCHIVED} 系统自动将其转移到存档中的商品; - {@code MANUAL_ARCHIVED} 销售者手动将其转移到存档中的商品; - {@code SEASONAL_AUTO_ARCHIVED} 季节性商品,系统自动将其转移到档案中; - {@code VISIBLE_WITH_FBO_STOCK} 剩余商品在FBO上,买家可以看到.
 */
public enum Productv5GetProductListRequestFilterFilterVisibility {

    ALL("ALL"),
    VISIBLE("VISIBLE"),
    INVISIBLE("INVISIBLE"),
    EMPTY_STOCK("EMPTY_STOCK"),
    NOT_MODERATED("NOT_MODERATED"),
    MODERATED("MODERATED"),
    DISABLED("DISABLED"),
    STATE_FAILED("STATE_FAILED"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    VALIDATION_STATE_PENDING("VALIDATION_STATE_PENDING"),
    VALIDATION_STATE_FAIL("VALIDATION_STATE_FAIL"),
    VALIDATION_STATE_SUCCESS("VALIDATION_STATE_SUCCESS"),
    TO_SUPPLY("TO_SUPPLY"),
    IN_SALE("IN_SALE"),
    REMOVED_FROM_SALE("REMOVED_FROM_SALE"),
    OVERPRICED("OVERPRICED"),
    CRITICALLY_OVERPRICED("CRITICALLY_OVERPRICED"),
    EMPTY_BARCODE("EMPTY_BARCODE"),
    BARCODE_EXISTS("BARCODE_EXISTS"),
    QUARANTINE("QUARANTINE"),
    ARCHIVED("ARCHIVED"),
    OVERPRICED_WITH_STOCK("OVERPRICED_WITH_STOCK"),
    PARTIAL_APPROVED("PARTIAL_APPROVED"),
    AUTO_ARCHIVED("AUTO_ARCHIVED"),
    MANUAL_ARCHIVED("MANUAL_ARCHIVED"),
    SEASONAL_AUTO_ARCHIVED("SEASONAL_AUTO_ARCHIVED"),
    VISIBLE_WITH_FBO_STOCK("VISIBLE_WITH_FBO_STOCK");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv5GetProductListRequestFilterFilterVisibility(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv5GetProductListRequestFilterFilterVisibility fromValue(String value) {
        for (Productv5GetProductListRequestFilterFilterVisibility candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
