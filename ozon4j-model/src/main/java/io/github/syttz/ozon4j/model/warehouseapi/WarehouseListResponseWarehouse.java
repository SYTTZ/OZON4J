package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class WarehouseListResponseWarehouse {

    /**
     * 认可的标志. {@code true},如果认可的认可在仓库里.
     */
    @JsonProperty("has_entrusted_acceptance")
    private Boolean hasEntrustedAcceptance;

    /**
     * 根据 rFBS 方案工作的标志: - {@code true}  库运行 rFBS 方案; - {@code false}  不运行 rFBS 方案.
     */
    @JsonProperty("is_rfbs")
    private Boolean isRfbs;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 预先打印收件文件的可能性.
     */
    @JsonProperty("can_print_act_in_advance")
    private Boolean canPrintActInAdvance;

    @JsonProperty("first_mile_type")
    private WarehouseFirstMileType firstMileType;

    /**
     * 标志着订单数量限制.
     */
    @JsonProperty("has_postings_limit")
    private Boolean hasPostingsLimit;

    /**
     * 由于隔离,仓库无法运行.
     */
    @JsonProperty("is_karantin")
    private Boolean isKarantin;

    /**
     * 预示仓库接收了大量的商品.
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    /**
     * 如果仓库与经济货物工作，则为 {@code true}
     */
    @JsonProperty("is_economy")
    private Boolean isEconomy;

    /**
     * 如果可以设定价格，则为 {@code true}
     */
    @JsonProperty("is_able_to_set_price")
    private Boolean isAbleToSetPrice;

    /**
     * 如果预排的出货，则为 {@code true}
     */
    @JsonProperty("is_presorted")
    private Boolean isPresorted;

    /**
     * 标志着可以改变仓库的时间表.
     */
    @JsonProperty("is_timetable_editable")
    private Boolean isTimetableEditable;

    /**
     * 限量最小值是可以在一个货物中带来的订单数量.
     */
    @JsonProperty("min_postings_limit")
    private Integer minPostingsLimit;

    /**
     * 没有限制,{@code -1}.
     */
    @JsonProperty("postings_limit")
    private Integer postingsLimit;

    /**
     * 仓库工作日数.
     */
    @JsonProperty("min_working_days")
    private Long minWorkingDays;

    /**
     * 库存状态. 库存状态与个人办公室状态的匹配: 卖家状态API 个人办公室状态 现在是---- 现在是-- 现在是 {@code new} 启动了 现在是 现在是 现在是 现在是 现在是 现在是 现在 现在是 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在 现在
     */
    @JsonProperty("status")
    private String status;

    /**
     * 仓库工作日.
     */
    @JsonProperty("working_days")
    private List<WarehouseListResponseWarehouseWorkingdaysItem> workingDays;
}
