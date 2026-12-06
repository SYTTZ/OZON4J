package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收件和转让文件的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2PostingFBSActListRelatedDocsActofacceptance {

    /**
     * 文件的创建日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 文件状态: - {@code FORMING} 还没有完成, - {@code FORMED} 已形成, - {@code CONFIRMED} 已签署Ozon, - {@code CONFIRMED_WITH_MISMATCH} 已签署Ozon, - {@code ACCEPTED_BY_CARGO_PLACES} 已通过货物站, - {@code PRINTED_CARRIAGE} 电子签名不需要, - {@code ERROR}, {@code UNKNOWN_ERROR} 错误.
     */
    @JsonProperty("document_status")
    private String documentStatus;
}
