package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CarriageCourierContactGetResponseContact {

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 这就是卖家的电话.
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 微信是卖家的.
     */
    @JsonProperty("wechat_nickname")
    private String wechatNickname;

    /**
     * 给快递员留言.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 最后更新的日期和时间在 UTC.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;
}
