package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1Certificate {

    /**
     * 现在,我们有个标识符.
     */
    @JsonProperty("certificate_id")
    private Integer certificateId;

    /**
     * 这是一个号码.
     */
    @JsonProperty("certificate_number")
    private String certificateNumber;

    /**
     * 他们的名字.
     */
    @JsonProperty("certificate_name")
    private String certificateName;

    /**
     * 像这样.
     */
    @JsonProperty("type_code")
    private String typeCode;

    /**
     * 现在,我们有个问题.
     */
    @JsonProperty("status_code")
    private String statusCode;

    /**
     * 符合要求的类型.
     */
    @JsonProperty("accordance_type_code")
    private String accordanceTypeCode;

    /**
     * 拒绝证书的原因.
     */
    @JsonProperty("rejection_reason_code")
    private String rejectionReasonCode;

    /**
     * 调研员的评论.
     */
    @JsonProperty("verification_comment")
    private String verificationComment;

    /**
     * 创建日期.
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
     * 行动结束日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("expire_date")
    private OffsetDateTime expireDate;

    /**
     * 附带证书的商品数量.
     */
    @JsonProperty("products_count")
    private Integer productsCount;
}
