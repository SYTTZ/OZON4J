package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class V2PostingFBSActGetPostingsResult {

    /**
     * 文件的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果追踪的商品，则为 {@code true}
     */
    @JsonProperty("is_blr_traceable")
    private Boolean isBlrTraceable;

    /**
     * 包装货物的盒子数量.
     */
    @JsonProperty("multi_box_qty")
    private Integer multiBoxQty;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 标签上的ScanIt编码.
     */
    @JsonProperty("scanit")
    private String scanit;

    /**
     * 发射状态.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 解密错误代码.
     */
    @JsonProperty("seller_error")
    private String sellerError;

    /**
     * 发送记录更新日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    /**
     * 发送记录的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<V2PostingFBSActGetProducts> products;
}
