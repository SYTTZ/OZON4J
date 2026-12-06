package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1WarehouseFboSellerListResponseWarehouse {

    @JsonProperty("address")
    private WarehouseAddress address;

    @JsonProperty("contacts")
    private WarehouseContacts contacts;

    /**
     * 给快递员留言.
     */
    @JsonProperty("courier_comment")
    private String courierComment;

    /**
     * 如果活动仓库，则为 {@code true}
     */
    @JsonProperty("is_active")
    private Boolean isActive;

    /**
     * 如果可通过快递运送，则为 {@code true}
     */
    @JsonProperty("is_pickup")
    private Boolean isPickup;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("seller_warehouse_id")
    private Long sellerWarehouseId;

    /**
     * 卖家的仓仓库名称称.
     */
    @JsonProperty("seller_warehouse_name")
    private String sellerWarehouseName;

    /**
     * 卖家的仓库工作日.
     */
    @JsonProperty("working_days")
    private List<WarehouseWorkingDay> workingDays;
}
