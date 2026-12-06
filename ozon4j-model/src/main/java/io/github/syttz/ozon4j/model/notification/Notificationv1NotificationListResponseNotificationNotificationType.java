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
public class Notificationv1NotificationListResponseNotificationNotificationType {

    /**
     * 通知类型的描述.
     */
    @JsonProperty("description")
    private String description;

    @JsonProperty("type")
    private Notificationv1NotificationListResponseNotificationNotificationTypeTypeEnum type;
}
