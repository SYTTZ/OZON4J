package io.github.syttz.ozon4j.model.performance.statistics;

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
public class SearchPromoProductsSKUStatisticsResponseRow {

    /**
     * Средняя стоимость клика в рублях.
     */
    @JsonProperty("avgCpc")
    private String avgCpc;

    /**
     * Идентификатор кампании.
     */
    @JsonProperty("campaignId")
    private Long campaignId;

    /**
     * Количество кликов.
     */
    @JsonProperty("clicks")
    private Long clicks;

    /**
     * Отношение числа кликов к числу показов — CTR.
     */
    @JsonProperty("ctr")
    private Double ctr;

    /**
     * Дата, за которую посчитана статистика.
     */
    @JsonProperty("date")
    private String date;

    /**
     * Дата добавления кампании.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("dateAdded")
    private OffsetDateTime dateAdded;

    /**
     * Доля рекламных расходов — ДРР.
     */
    @JsonProperty("drr")
    private Double drr;

    /**
     * Расход в рублях.
     */
    @JsonProperty("expense")
    private String expense;

    /**
     * Количество заказов модели.
     */
    @JsonProperty("modelOrders")
    private Long modelOrders;

    /**
     * Стоимость заказов модели в рублях.
     */
    @JsonProperty("modelSales")
    private String modelSales;

    /**
     * Количество заказов.
     */
    @JsonProperty("orders")
    private Long orders;

    /**
     * Цена товара в рублях.
     */
    @JsonProperty("price")
    private String price;

    /**
     * Стоимость заказов в рублях.
     */
    @JsonProperty("sales")
    private String sales;

    /**
     * Идентификатор товара в системе Ozon — SKU.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * Количество добавлений товара в корзину.
     */
    @JsonProperty("toCart")
    private Long toCart;

    /**
     * Количество показов.
     */
    @JsonProperty("views")
    private Long views;
}
