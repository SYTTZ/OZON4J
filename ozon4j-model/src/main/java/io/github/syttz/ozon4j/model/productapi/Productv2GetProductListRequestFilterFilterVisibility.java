package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品视觉过器: - {@code ALL} 所有商品,除了档案; - {@code VISIBLE} 商品,可见于买家; - {@code INVISIBLE} 商品,可见于买家; - {@code EMPTY_STOCK} 商品,未表示存在; - {@code NOT_MODERATED} 商品,未经调节; - {@code MODERATED} 商品,未经调节; - {@code VISIBLE} 商品,可见于买家,但无法购买; - {@code STATE_FAILED} 商品,在价格过于,已完成制作; - ZZX11XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
 */
public enum Productv2GetProductListRequestFilterFilterVisibility {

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
    VISIBLE_WITH_FBO_STOCK("VISIBLE_WITH_FBO_STOCK"),
    SHOWCASE_SELECT_ACTIVE("SHOWCASE_SELECT_ACTIVE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv2GetProductListRequestFilterFilterVisibility(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv2GetProductListRequestFilterFilterVisibility fromValue(String value) {
        for (Productv2GetProductListRequestFilterFilterVisibility candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
