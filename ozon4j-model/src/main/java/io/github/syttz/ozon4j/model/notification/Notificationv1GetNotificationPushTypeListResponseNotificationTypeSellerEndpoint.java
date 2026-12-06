package io.github.syttz.ozon4j.model.notification;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知类型的URL.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Notificationv1GetNotificationPushTypeListResponseNotificationTypeSellerEndpoint {

    /**
     * 查看一个 URL 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 现在,我们可以找到一个.
     */
    @JsonProperty("url")
    private String url;
}
