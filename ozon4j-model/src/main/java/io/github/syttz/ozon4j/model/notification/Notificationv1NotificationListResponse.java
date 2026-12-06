package io.github.syttz.ozon4j.model.notification;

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
public class Notificationv1NotificationListResponse {

    /**
     * 关于可用性URL状态的限制值的信息.
     */
    @JsonProperty("availability_status_thresholds")
    private List<Notificationv1NotificationListResponseThreshold> availabilityStatusThresholds;

    /**
     * 连接的URL总数.
     */
    @JsonProperty("total_count")
    private Long totalCount;

    /**
     * 链接的URL.
     */
    @JsonProperty("urls")
    private List<Notificationv1NotificationListResponseNotification> urls;
}
