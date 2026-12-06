package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActs {

    /**
     * 文件的标识符.
     */
    @JsonProperty("act_id")
    private Long actId;

    /**
     * 文件号码.
     */
    @JsonProperty("act_number")
    private String actNumber;

    @JsonProperty("act_state")
    private Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsActStateEnum actState;

    /**
     * 文件的创建日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("created_date")
    private String createdDate;

    /**
     * 文件可以完成的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("deadline_utc")
    private OffsetDateTime deadlineUtc;

    @JsonProperty("summary")
    private Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsSummary summary;

    @JsonProperty("type")
    private Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsTypeEnum type;
}
