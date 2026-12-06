package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 清算的原因: - {@code ECONOM_UTILIZATION}  收回 经济; - {@code SELLER_UTILIZATION} 您订购了退货; - {@code MISSED_DEADLINE} 您未按期收回收回款; - {@code MISSED_COURIER_DELIVERY} 您未接受快递员的回款; - {@code PROHIBITED_FOR_SALE} 商品禁止销售; - {@code EXPIRED} 商品的使用期限过期; - {@code DAMAGED_DUE_TO_PACKAGING} 商品包装时损坏; - {@code DAMAGED_BY_CUSTOMER} 商品被买家损坏; - {@code SPILLED_DUE_TO_PACKAGING} 包装时货物流出或醒来; - {@code OZON_DEFECT}  Ozon 错误的婚姻; - {@code OZON_LOSS}  Ozon 错误的损失; - {@code OTHER} 其他原因; - {@code REZON} 未确定; - {@code AUTODISPOSAL_STOCK} 自动利用流出; - {@code RETURNS_AUTO_INVALID} 自动利用返回和废弃不有效商品; - {@code RETURNS_AUTO_VALID} 自动利用返回和废弃有效商品; ,我知道,我知道,我知道,
 */
public enum Analyticsv1AnalyticsDecommissionedGoodsResponseItemDisposeReasonEnum {

    ECONOM_UTILIZATION("ECONOM_UTILIZATION"),
    SELLER_UTILIZATION("SELLER_UTILIZATION"),
    MISSED_DEADLINE("MISSED_DEADLINE"),
    MISSED_COURIER_DELIVERY("MISSED_COURIER_DELIVERY"),
    PROHIBITED_FOR_SALE("PROHIBITED_FOR_SALE"),
    EXPIRED("EXPIRED"),
    DAMAGED_DUE_TO_PACKAGING("DAMAGED_DUE_TO_PACKAGING"),
    DAMAGED_BY_CUSTOMER("DAMAGED_BY_CUSTOMER"),
    SPILLED_DUE_TO_PACKAGING("SPILLED_DUE_TO_PACKAGING"),
    OZON_DEFECT("OZON_DEFECT"),
    OZON_LOSS("OZON_LOSS"),
    OTHER("OTHER"),
    REZON("REZON"),
    AUTODISPOSAL_STOCK("AUTODISPOSAL_STOCK"),
    RETURNS_AUTO_INVALID("RETURNS_AUTO_INVALID"),
    RETURNS_AUTO_VALID("RETURNS_AUTO_VALID"),
    TRUSTBASED_ACCEPTANCE("TRUSTBASED_ACCEPTANCE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsResponseItemDisposeReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsResponseItemDisposeReasonEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsResponseItemDisposeReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
