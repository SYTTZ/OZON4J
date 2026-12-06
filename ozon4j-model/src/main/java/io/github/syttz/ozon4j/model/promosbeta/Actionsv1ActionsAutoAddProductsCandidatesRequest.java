package io.github.syttz.ozon4j.model.promosbeta;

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
public class Actionsv1ActionsAutoAddProductsCandidatesRequest {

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
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.例如,如果是{@code offset = 10},答案将从找到的第11个元素开始.
     *
     * 默认值：0
     */
    @JsonProperty("offset")
    private Long offset;
}
