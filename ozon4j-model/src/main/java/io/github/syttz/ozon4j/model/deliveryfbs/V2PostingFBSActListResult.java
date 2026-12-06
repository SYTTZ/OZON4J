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
public class V2PostingFBSActListResult {

    /**
     * 运输标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 交货方式的名称.
     */
    @JsonProperty("delivery_method_name")
    private String deliveryMethodName;

    /**
     * 交付服务的集成类型: - {@code ozon} 通过Ozon物流交付. - {@code 3pl} 交付由外部服务,卖家注册订单.
     */
    @JsonProperty("integration_type")
    private String integrationType;

    /**
     * 货物位数.
     */
    @JsonProperty("containers_count")
    private Integer containersCount;

    /**
     * 运输状态.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 运输日期.
     */
    @JsonProperty("departure_date")
    private String departureDate;

    /**
     * 发货记录的日期.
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
     * 运输记录更新日期.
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
     * 收件和转让文件的类型,
     */
    @JsonProperty("act_type")
    private String actType;

    /**
     * 部分运输的标志. {@code true},如果运输是部分的. 部分运输意味着运输被分为几个部分,每个部分形成单独的行为.
     */
    @JsonProperty("is_partial")
    private Boolean isPartial;

    /**
     * 现在的运输中未被运送的货物存在的标志.
     */
    @JsonProperty("has_postings_for_next_carriage")
    private Boolean hasPostingsForNextCarriage;

    /**
     * 部分运输的顺序号码.
     */
    @JsonProperty("partial_num")
    private Long partialNum;

    @JsonProperty("related_docs")
    private V2PostingFBSActListRelatedDocs relatedDocs;
}
