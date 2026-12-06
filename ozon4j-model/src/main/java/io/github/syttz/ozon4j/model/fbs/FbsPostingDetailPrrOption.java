package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于运输服务的信息,适用于销售商或集成服务的KGT运输.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbsPostingDetailPrrOption {

    /**
     * 装卸工作服务代码: - {@code lift} 升降机上升. - {@code stairs} 升降机上升. - {@code none} 买家拒绝服务,不需要提升货物. - {@code delivery_default} 送货包括价格,根据报价条件,必须把货物送到楼层.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 子向卖家支付的服务费用.
     */
    @JsonProperty("price")
    private String price;

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 货物需要抬起的楼层.
     */
    @JsonProperty("floor")
    private String floor;
}
