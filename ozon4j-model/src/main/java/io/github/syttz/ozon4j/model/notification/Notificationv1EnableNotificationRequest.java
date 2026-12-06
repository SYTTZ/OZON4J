package io.github.syttz.ozon4j.model.notification;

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
public class Notificationv1EnableNotificationRequest {

    /**
     * 输入: - ZX100XZZ 启动通知; - ZX101XZZ 关闭通知.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 查看一个 URL 标识符.
     */
    @JsonProperty("id")
    private Long id;
}
