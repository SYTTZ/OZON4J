package io.github.syttz.ozon4j.model.certificationapi;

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
public class V1ProductCertificateListRequest {

    /**
     * 卖家系统中的商品标识符  标签与证书的关联.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 证书的状态. 如果需要特定的标识符书,请输入参数.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 证书类型. 如果需要特定类型的证书,请输入参数.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 列表的页面. 最少值为 1.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的物体数量. 值从1到1000.
     */
    @JsonProperty("page_size")
    private Integer pageSize;
}
