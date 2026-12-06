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
public class Notificationv1GetNotificationPushTypeListResponseNotificationType {

    /**
     * 描述.
     */
    @JsonProperty("description")
    private String description;

    @JsonProperty("seller_endpoint")
    private Notificationv1GetNotificationPushTypeListResponseNotificationTypeSellerEndpoint sellerEndpoint;

    @JsonProperty("type")
    private Notificationv1GetNotificationPushTypeListResponseNotificationTypeTypeEnum type;
}
