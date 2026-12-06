package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImportProductRequestPromotion {

    /**
     * 动作操作属性: - {@code ENABLE} 启动, - {@code DISABLE} 关闭, - {@code UNKNOWN} 没有改变任何东西,默认传输.
     *
     * 默认值：UNKNOWN
     */
    @JsonProperty("operation")
    private ImportProductRequestPromotionOperation operation;

    /**
     * 股票类型: - {@code REVIEWS_PROMO} 股票 快速收集反.
     *
     * 默认值：REVIEWS_PROMO
     */
    @JsonProperty("type")
    private ImportProductRequestPromotionType type;
}
