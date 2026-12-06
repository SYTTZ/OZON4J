package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SellerserviceanalyticsDimension {

    unknownDimension("unknownDimension"),
    sku("sku"),
    spu("spu"),
    day("day"),
    week("week"),
    month("month"),
    year("year"),
    category1("category1"),
    category2("category2"),
    brand("brand"),
    modelID("modelID"),
    descriptionType("descriptionType");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerserviceanalyticsDimension(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerserviceanalyticsDimension fromValue(String value) {
        for (SellerserviceanalyticsDimension candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
