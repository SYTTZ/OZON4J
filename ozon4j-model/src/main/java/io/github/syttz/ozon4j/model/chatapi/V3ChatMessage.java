package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class V3ChatMessage {

    @JsonProperty("context")
    private ChatMessageContext context;

    /**
     * 信息的创建日期.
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
     * 包含一个Markdown格式的消息.
     */
    @JsonProperty("data")
    private List<String> data;

    /**
     * 标志着信息包含图像.
     */
    @JsonProperty("is_image")
    private Boolean isImage;

    /**
     * 这表明你已经读到.
     */
    @JsonProperty("is_read")
    private Boolean isRead;

    /**
     * 信息的标识符.
     */
    @JsonProperty("message_id")
    private Long messageId;

    /**
     * 图像调节状态.
     */
    @JsonProperty("moderate_image_status")
    private ChatMessageModerateImageStatus moderateImageStatus;

    @JsonProperty("user")
    private V3User user;
}
