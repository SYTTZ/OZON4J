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
public class Notificationv1NotificationListRequest {

    /**
     * 访问 URL 信息: - {@code GREEN} 活跃; - {@code YELLOW} 不稳定; - {@code RED} 无法访问.
     */
    @JsonProperty("availability_statuses")
    private List<Notificationv1NotificationListRequestAvailabilityStatusEnum> availabilityStatuses;

    /**
     * 答案中的元素数量.
     *
     * 默认值：100
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("sort_dir")
    private Notificationv1NotificationListRequestSortDirEnum sortDir;
}
