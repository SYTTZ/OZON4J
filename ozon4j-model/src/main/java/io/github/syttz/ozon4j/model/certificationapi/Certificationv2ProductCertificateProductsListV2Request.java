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
public class Certificationv2ProductCertificateProductsListV2Request {

    /**
     * 通过 [/v1/product/certificate/list]#operation/CertificateList来获得证书的身份.
     */
    @JsonProperty("certificate_id")
    private Integer certificateId;

    @JsonProperty("filter")
    private Certificationv2ProductCertificateProductsListV2RequestFilter filter;

    /**
     * 在页面上最后值的标识符. 在第一个查询时,请空置这个字段.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;
}
