package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 供货单发货地址信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsCustomerAddress {

    /**
     * 地址是文字形式的.
     */
    @JsonProperty("address_tail")
    private String addressTail;

    /**
     * 交货城市.
     */
    @JsonProperty("city")
    private String city;

    /**
     * 关于订单的评论.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 交货国
     */
    @JsonProperty("country")
    private String country;

    /**
     * 交货区.
     */
    @JsonProperty("district")
    private String district;

    /**
     * 纬度.
     */
    @JsonProperty("latitude")
    private Double latitude;

    /**
     * 经度.
     */
    @JsonProperty("longitude")
    private Double longitude;

    /**
     * 供货单商3PL的订单点代码.
     */
    @JsonProperty("provider_pvz_code")
    private String providerPvzCode;

    /**
     * 订单点的代码.
     */
    @JsonProperty("pvz_code")
    private Long pvzCode;

    /**
     * 交货区域.
     */
    @JsonProperty("region")
    private String region;

    /**
     * 收件人邮件表.
     */
    @JsonProperty("zip_code")
    private String zipCode;
}
