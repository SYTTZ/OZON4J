package io.github.syttz.ozon4j.model.cancelreason;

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
public class V1CancelReasonListByPostingResponseReason {

    /**
     * 取消原因的标识: - {@code 501}  Ozon 延迟了送货时间; - {@code 502}    取消了部分商品的订单; - {@code 503}  没有使用折扣或促销码; - {@code 504}  想更改订单并重新订单; - {@code 505}  过长时间等; - {@code 506}   价格更便宜; - {@code 508}   找不到合适的原因; - {@code 710}   给出错误的地址.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 取消的原因.
     */
    @JsonProperty("name")
    private String name;
}
