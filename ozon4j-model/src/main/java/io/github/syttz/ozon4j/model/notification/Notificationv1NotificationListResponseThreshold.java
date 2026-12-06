package io.github.syttz.ozon4j.model.notification;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 访问 URL 状态的边界值.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Notificationv1NotificationListResponseThreshold {

    /**
     * 访问状态: - {@code GREEN} 活跃; - {@code YELLOW} 不稳定; - {@code RED} 无法访问.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 答案时间的数值是毫秒.
     */
    @JsonProperty("threshold")
    private Long threshold;
}
