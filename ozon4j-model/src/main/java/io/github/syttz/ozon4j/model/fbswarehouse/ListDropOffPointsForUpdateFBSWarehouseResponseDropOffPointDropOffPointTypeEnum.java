package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 项目类型: - {@code PVZ} 订单发放地点; - {@code PPZ} 订单接收地点; - {@code SC} 分类中心.
 */
public enum ListDropOffPointsForUpdateFBSWarehouseResponseDropOffPointDropOffPointTypeEnum {

    PVZ("PVZ"),
    PPZ("PPZ"),
    SC("SC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ListDropOffPointsForUpdateFBSWarehouseResponseDropOffPointDropOffPointTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ListDropOffPointsForUpdateFBSWarehouseResponseDropOffPointDropOffPointTypeEnum fromValue(String value) {
        for (ListDropOffPointsForUpdateFBSWarehouseResponseDropOffPointDropOffPointTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
