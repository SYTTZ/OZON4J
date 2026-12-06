package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostingPostingFBSActCreateRequest {

    /**
     * 货物接收的数量. 如果您连接到信托接收,请使用这个设置,如果您在信托接收站上运送订单.
     */
    @JsonProperty("containers_count")
    private Integer containersCount;

    /**
     * 对于 realFBS存储器,使用 [/v2/delivery-method/list]#operation/WarehouseAPI_DeliveryMethodListV2) 来获取.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 运输日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("departure_date")
    private OffsetDateTime departureDate;
}
