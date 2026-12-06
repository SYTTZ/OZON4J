package io.github.syttz.ozon4j.model.draftpickup;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftPickupDlvEditRequestDeliveryDetails {

    /**
     * 现在,我有个地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 评论.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 交货日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date")
    private OffsetDateTime date;

    /**
     * 发送者的身份.
     */
    @JsonProperty("sender_name")
    private String senderName;

    /**
     * 发送者的电话号码.
     */
    @JsonProperty("sender_phone")
    private String senderPhone;
}
