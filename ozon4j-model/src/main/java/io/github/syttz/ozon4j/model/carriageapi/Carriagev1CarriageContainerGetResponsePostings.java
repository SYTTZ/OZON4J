package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerGetResponsePostings {

    /**
     * 行动与发射.
     */
    @JsonProperty("available_actions")
    private List<String> availableActions;

    /**
     * 发货开始处理的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("in_process_at")
    private OffsetDateTime inProcessAt;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<Carriagev1CarriageContainerGetResponsePostingsProducts> products;

    /**
     * 货物位置分类类型: - {@code sort} 分类; - {@code non-sort} 不分类.
     */
    @JsonProperty("sort_type")
    private String sortType;

    /**
     * 发货量为几公斤.
     */
    @JsonProperty("weight")
    private Double weight;
}
