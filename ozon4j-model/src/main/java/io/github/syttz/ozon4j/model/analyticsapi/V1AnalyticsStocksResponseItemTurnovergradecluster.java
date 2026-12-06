package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物流动性状态在集群中: - {@code UNSPECIFIED} 值未确定. - {@code TURNOVER_GRADE_NONE} 没有流动性状态. - {@code DEFICIT} 缺陷.货物剩余量足以28天. - {@code POPULAR} 非常受欢迎.货物剩余量足以2856天. - {@code ACTUAL} 受欢迎.货物剩余量足以56120天. - {@code SURPLUS} 过剩. 商品销售速度慢,剩余时间超过120天. - {@code NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code RESTRICTED_NO_SALES} 没有销售和剩余时间在过去28天. - {@code RESTRICTED_NO_SALES} 没有销售,有限. 为了计算新商品的流动性,我们在交付后60天内收集数据. - {@code WAITING_FOR_SUPPLY} 我们预计交付. 库存没有剩余可销售. 现在没有残留物. - {@code WAS_ACTUAL} 是流行的. 货物是流行的56天. 现在没有残留物. - {@code WAS_SURPLUS} 是过剩的. 货物是过剩的56天. 现在没有残留物.
 */
public enum V1AnalyticsStocksResponseItemTurnovergradecluster {

    UNSPECIFIED("UNSPECIFIED"),
    TURNOVER_GRADE_NONE("TURNOVER_GRADE_NONE"),
    DEFICIT("DEFICIT"),
    POPULAR("POPULAR"),
    ACTUAL("ACTUAL"),
    SURPLUS("SURPLUS"),
    NO_SALES("NO_SALES"),
    WAS_NO_SALES("WAS_NO_SALES"),
    RESTRICTED_NO_SALES("RESTRICTED_NO_SALES"),
    COLLECTING_DATA("COLLECTING_DATA"),
    WAITING_FOR_SUPPLY("WAITING_FOR_SUPPLY"),
    WAS_DEFICIT("WAS_DEFICIT"),
    WAS_POPULAR("WAS_POPULAR"),
    WAS_ACTUAL("WAS_ACTUAL"),
    WAS_SURPLUS("WAS_SURPLUS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsStocksResponseItemTurnovergradecluster(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsStocksResponseItemTurnovergradecluster fromValue(String value) {
        for (V1AnalyticsStocksResponseItemTurnovergradecluster candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
