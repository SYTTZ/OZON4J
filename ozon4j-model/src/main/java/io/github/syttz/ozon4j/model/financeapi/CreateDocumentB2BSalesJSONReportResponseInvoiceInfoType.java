package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 文件类型: - {@code UPD} - 统计数据; - {@code UKD} - 统计数据.
 */
public enum CreateDocumentB2BSalesJSONReportResponseInvoiceInfoType {

    UPD("UPD"),
    UKD("UKD");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CreateDocumentB2BSalesJSONReportResponseInvoiceInfoType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CreateDocumentB2BSalesJSONReportResponseInvoiceInfoType fromValue(String value) {
        for (CreateDocumentB2BSalesJSONReportResponseInvoiceInfoType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
