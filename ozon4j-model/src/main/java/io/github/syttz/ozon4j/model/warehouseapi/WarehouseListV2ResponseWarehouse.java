package io.github.syttz.ozon4j.model.warehouseapi;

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
public class WarehouseListV2ResponseWarehouse {

    @JsonProperty("address_info")
    private WarehouseAddressInfo addressInfo;

    @JsonProperty("carriage_label_type")
    private WarehouseCarriageLabelTypeEnum carriageLabelType;

    /**
     * 给快递员留言.
     */
    @JsonProperty("courier_comment")
    private String courierComment;

    /**
     * 电话号码是为了联系快递员.
     */
    @JsonProperty("courier_phones")
    private List<String> courierPhones;

    /**
     * 仓库的日期和时间.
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
     * 运输时间只有几分钟.
     */
    @JsonProperty("cut_in_time")
    private Long cutInTime;

    @JsonProperty("first_mile")
    private WarehouseFirstMile firstMile;

    /**
     * 预示了信任接收器的连接.
     */
    @JsonProperty("has_entrusted_acceptance")
    private Boolean hasEntrustedAcceptance;

    /**
     * 标志着订单数量限制.
     */
    @JsonProperty("has_postings_limit")
    private Boolean hasPostingsLimit;

    /**
     * 车组的标志.
     */
    @JsonProperty("is_auto_assembly")
    private Boolean isAutoAssembly;

    /**
     * 快速到达客户的时间从60分钟.
     */
    @JsonProperty("is_comfort")
    private Boolean isComfort;

    /**
     * 快速交货标志. 交货时间到买家时不超过60分钟.
     */
    @JsonProperty("is_express")
    private Boolean isExpress;

    /**
     * 预示仓库接收了大量的商品.
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    /**
     * 根据 rFBS 方案的仓库工作标志.
     */
    @JsonProperty("is_rfbs")
    private Boolean isRfbs;

    /**
     * 交通卡的印记标志.
     */
    @JsonProperty("is_waybill_enabled")
    private Boolean isWaybillEnabled;

    /**
     * 只有一个单次的订单.
     */
    @JsonProperty("min_postings_limit")
    private Integer minPostingsLimit;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 如果是{@code null}值,则库存是活跃的.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("pause_at")
    private OffsetDateTime pauseAt;

    /**
     * 库存电话号码.
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 订单的限量,如果没有限量,{@code -1}.
     */
    @JsonProperty("postings_limit")
    private Integer postingsLimit;

    /**
     * 最短的时间是几分钟.
     */
    @JsonProperty("sla_cut_in")
    private Long slaCutIn;

    /**
     * 库存的状态.
     */
    @JsonProperty("status")
    private String status;

    @JsonProperty("timetable")
    private WarehouseTimetable timetable;

    /**
     * 库数据最后更新的日期和时间.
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
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 库类型.
     */
    @JsonProperty("warehouse_type")
    private String warehouseType;

    /**
     * 选号表的印记标志.
     */
    @JsonProperty("with_item_list")
    private Boolean withItemList;

    /**
     * 仓库工作日: - {@code UNSPECIFIED}  值未确定; - {@code MONDAY} 周一; - {@code TUESDAY} 周二; - {@code WEDNESDAY} 周三; - {@code THURSDAY} 周四; - {@code FRIDAY} 周五; - {@code SATURDAY} 周六; - {@code SUNDAY} 周日.
     */
    @JsonProperty("working_days")
    private List<WarehouseWorkingDaysEnum> workingDays;
}
