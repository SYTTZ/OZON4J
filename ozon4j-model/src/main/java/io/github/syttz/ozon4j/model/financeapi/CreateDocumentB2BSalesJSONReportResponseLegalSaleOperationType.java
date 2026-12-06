package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 操作类型: - {@code DELIVERY} 发送, - {@code RETURN} 返回.
 */
public enum CreateDocumentB2BSalesJSONReportResponseLegalSaleOperationType {

    DELIVERY("DELIVERY"),
    RETURN("RETURN");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CreateDocumentB2BSalesJSONReportResponseLegalSaleOperationType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CreateDocumentB2BSalesJSONReportResponseLegalSaleOperationType fromValue(String value) {
        for (CreateDocumentB2BSalesJSONReportResponseLegalSaleOperationType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
