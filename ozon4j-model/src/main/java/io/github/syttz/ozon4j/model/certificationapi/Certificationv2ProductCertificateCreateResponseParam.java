package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Certificationv2ProductCertificateCreateResponseParam {

    /**
     * 对于{@code state = INVALID}的参数错误.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 证书参数名称: - {@code NAME} 名称; - {@code CERTIFICATE_TYPE} 类型; - {@code NUMBER} 号码; - {@code FILES} 文件,有证书编码的 Base64; - {@code CERTIFICATE_COUNTRY} 发行国家; - {@code ACCORDANCE_TYPE} 认证标准; - {@code SKUS}  Ozon系统中的商品标识符列表, SKU; - {@code ISSUE_DATE} 发布日期; - {@code EXPIRED_DATE} 期期; - {@code LINK_TO_REGISTRY} 向国家注册链接; - {@code PRODUCT_TYPE} 类型的商品; - ZX111XZZ 期不限.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 如果是{@code params.name = NUMBER},则为证书号码的面具或定期表达.
     */
    @JsonProperty("number_mask")
    private List<String> numberMask;

    @JsonProperty("state")
    private Certificationv2ProductCertificateCreateResponseParamStateEnum state;
}
