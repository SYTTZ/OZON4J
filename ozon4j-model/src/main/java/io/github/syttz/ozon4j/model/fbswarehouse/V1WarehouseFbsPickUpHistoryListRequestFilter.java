package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseFbsPickUpHistoryListRequestFilter {

    /**
     * 运输日期.
     */
    @JsonProperty("planned_date")
    private String plannedDate;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private List<Long> warehouseId;

    /**
     * 如果预计出货，则为 {@code true}
     */
    @JsonProperty("was_planned")
    private Boolean wasPlanned;
}
