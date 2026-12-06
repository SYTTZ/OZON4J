package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品的视角过器: - {@code ALL} 除了档案之外的所有商品; - {@code VALIDATION_STATE_FAIL} 未经过预审验证人验证的商品; - {@code TO_SUPPLY} 准备出售的商品; - {@code IN_SALE} 出售的商品; - {@code REMOVED_FROM_SALE} 隐藏于买家的商品; - {@code PARTIAL_APPROVED} 需要修复的警告商品; - {@code IMAGE_ABSENT} 没有照片的商品; - {@code ARCHIVED} 存档中的商品; - 自动存档的商品; - 手动存档的商品.
 */
public enum ReportCreateCompanyProductsReportRequestVisibility {

    ALL("ALL"),
    VALIDATION_STATE_FAIL("VALIDATION_STATE_FAIL"),
    TO_SUPPLY("TO_SUPPLY"),
    IN_SALE("IN_SALE"),
    REMOVED_FROM_SALE("REMOVED_FROM_SALE"),
    PARTIAL_APPROVED("PARTIAL_APPROVED"),
    IMAGE_ABSENT("IMAGE_ABSENT"),
    ARCHIVED("ARCHIVED"),
    AUTO_ARCHIVED("AUTO_ARCHIVED"),
    MANUAL_ARCHIVED("MANUAL_ARCHIVED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ReportCreateCompanyProductsReportRequestVisibility(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ReportCreateCompanyProductsReportRequestVisibility fromValue(String value) {
        for (ReportCreateCompanyProductsReportRequestVisibility candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
