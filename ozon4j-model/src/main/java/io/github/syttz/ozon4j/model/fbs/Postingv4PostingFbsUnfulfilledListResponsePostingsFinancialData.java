package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格,折扣,支付和佣金的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialData {

    /**
     * 订单发送地区的代码.
     */
    @JsonProperty("cluster_from")
    private String clusterFrom;

    /**
     * 订单的地区代码.
     */
    @JsonProperty("cluster_to")
    private String clusterTo;

    /**
     * 商品列表在订单中.
     */
    @JsonProperty("products")
    private List<Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialDataProducts> products;
}
