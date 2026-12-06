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
public class Notificationv1GetNotificationPushTypeListResponse {

    /**
     * 它们是各种各样的通报.
     */
    @JsonProperty("types")
    private List<Notificationv1GetNotificationPushTypeListResponseNotificationType> types;
}
