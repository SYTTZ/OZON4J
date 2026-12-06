package io.github.syttz.ozon4j.model.promos;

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
public class Actionsv2ActionsAutoAddProductsUpdateRequest {

    /**
     * 股票的标识符.
     */
    @JsonProperty("action_id")
    private Long actionId;

    /**
     * 根据{@code result.auto_add_dates}参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos).
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("auto_add_date")
    private OffsetDateTime autoAddDate;

    /**
     * 需要添加或更新的商品列表.
     */
    @JsonProperty("products")
    private List<Actionsv2ActionsAutoAddProductsUpdateRequestProductToActivate> products;
}
