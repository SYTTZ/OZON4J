package io.github.syttz.ozon4j.model.reviewapibeta;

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
public class Reviewv1ReviewFirstReviewsCollectionProductListResponseItems {

    /**
     * 商品激活日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("activation_at")
    private OffsetDateTime activationAt;

    /**
     * 如果商品参与收集反，则为 {@code true}
     */
    @JsonProperty("in_promotion")
    private Boolean inPromotion;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
