package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 财务数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv1PostingFbpListResponsePostingsFinancialData {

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
     * 运输费用.
     */
    @JsonProperty("delivery_amount")
    private Double deliveryAmount;

    /**
     * 商品列表在订单中.
     */
    @JsonProperty("products")
    private List<Postingv1PostingFbpListResponsePostingsFinancialDataProducts> products;
}
