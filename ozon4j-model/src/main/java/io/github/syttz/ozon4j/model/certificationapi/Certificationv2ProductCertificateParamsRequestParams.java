package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 建立证书的设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Certificationv2ProductCertificateParamsRequestParams {

    @JsonProperty("accordance_type")
    private Certificationv2ProductCertificateParamsRequestParamsAccordanceTypeEnum accordanceType;

    /**
     * 证书发行国家代码.
     *
     * 长度：最多 2 个字符。
     */
    @JsonProperty("certificate_country")
    private String certificateCountry;

    @JsonProperty("certificate_type")
    private Certificationv2ProductCertificateParamsRequestParamsCertificateTypeEnum certificateType;

    @JsonProperty("expired_date")
    private Certificationv2ProductCertificateParamsRequestParamsExpiredDate expiredDate;

    /**
     * 证书文件. 总文件大小不超过10MB.
     */
    @JsonProperty("files")
    private List<Certificationv2ProductCertificateParamsRequestParamsFile> files;

    /**
     * 证书的发行日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("issue_date")
    private OffsetDateTime issueDate;

    /**
     * 链接到国家登记册.
     */
    @JsonProperty("link_to_registry")
    private String linkToRegistry;

    /**
     * 证书名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 证书号码.
     */
    @JsonProperty("number")
    private String number;

    @JsonProperty("product_type")
    private Certificationv2ProductCertificateParamsRequestParamsProductTypeEnum productType;

    /**
     * 在 Ozon  SKU 系统中的商品标识符列表.
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
