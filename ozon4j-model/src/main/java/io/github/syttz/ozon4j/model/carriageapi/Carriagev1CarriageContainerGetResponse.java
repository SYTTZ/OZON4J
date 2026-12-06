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
public class Carriagev1CarriageContainerGetResponse {

    /**
     * 随着货物座椅的操作: - {@code approve} 确认组合; - {@code get_label_container} 获取标签; - {@code delete} 删除; - {@code place_box_into_pallet} 添加盒子到托盘上; - {@code remove_box_from_pallet} 从托盘上取出盒子; - {@code place_posting_into_container} 将发货转移到其他托盘; - {@code remove_posting_from_container} 取出货物座椅; - {@code get_documents} 获取交通上架.
     */
    @JsonProperty("available_actions")
    private List<String> availableActions;

    /**
     * 这就是货物位.
     */
    @JsonProperty("cargo_type")
    private String cargoType;

    /**
     * 货物位置标识符.
     */
    @JsonProperty("container_id")
    private Long containerId;

    /**
     * 货物站号码.
     */
    @JsonProperty("container_number")
    private Integer containerNumber;

    /**
     * 货物地点的发货量.
     */
    @JsonProperty("count_of_postings")
    private Integer countOfPostings;

    /**
     * 货物站的创建日期是 UTC.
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
     * 您的家长的货物位置标识符.
     */
    @JsonProperty("parent_container_id")
    private Long parentContainerId;

    /**
     * 列出了发货物.
     */
    @JsonProperty("postings")
    private List<Carriagev1CarriageContainerGetResponsePostings> postings;

    /**
     * 公司的货物位置.
     */
    @JsonProperty("related_container_ids")
    private List<Long> relatedContainerIds;

    /**
     * 货物位置分类类型: - {@code sort} 分类; - {@code non-sort} 不分类.
     */
    @JsonProperty("sort_type")
    private String sortType;

    /**
     * 货物站的状态.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 仓库时钟带的货物站的创建日期.
     */
    @JsonProperty("warehouse_date")
    private String warehouseDate;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;

    /**
     * 货物总量在货物位置,公斤.
     */
    @JsonProperty("weight")
    private Double weight;
}
