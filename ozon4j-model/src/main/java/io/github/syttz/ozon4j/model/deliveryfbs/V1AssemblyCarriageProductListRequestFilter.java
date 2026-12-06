package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AssemblyCarriageProductListRequestFilter {

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 按时间过器,卖家需要收到订单. 时间开始. 格式:{@code YYYY-MM-DDThh:mm:ss.mcsZ}. 例子:{@code 2020-03-18T07:34:50.359Z}.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cutoff_from")
    private OffsetDateTime cutoffFrom;

    /**
     * 按时间过器,卖家需要收到订单. 时间结束. 格式:{@code YYYY-MM-DDThh:mm:ss.mcsZ}. 例子:{@code 2020-03-18T07:34:50.359Z}.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cutoff_to")
    private OffsetDateTime cutoffTo;

    /**
     * 通过 [/v1/delivery-method/list] (#operation/WarehouseAPI_DeliveryMethodList) 获取可使用.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;
}
