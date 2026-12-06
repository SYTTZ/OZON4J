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
public class Notificationv1CheckNotificationResponse {

    /**
     * 检查时出现的错误.
     */
    @JsonProperty("errors")
    private List<Notificationv1CheckNotificationResponseError> errors;

    /**
     * 如果URL 已活跃，则为 {@code true}
     */
    @JsonProperty("is_active")
    private Boolean isActive;
}
