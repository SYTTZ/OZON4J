package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1UpdateWarehouseFBSRequest {

    @JsonProperty("address_coordinates")
    private V1UpdateWarehouseFBSRequestAddressCoordinates addressCoordinates;

    /**
     * 仓库名称.
     *
     * 长度：至少 100 个字符。
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("options")
    private V1UpdateWarehouseFBSRequestOptions options;

    /**
     * 库存电话号码.
     *
     * 格式：+7(XXX)XXX-XX-XX
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库工作日: - {@code MONDAY} 周一; - {@code TUESDAY} 周二; - {@code WEDNESDAY} 周三; - {@code THURSDAY} 周四; - {@code FRIDAY} 周五; - {@code SATURDAY} 周六; - {@code SUNDAY} 周日.
     *
     * 取值范围：最小值 5，最大值 7。
     */
    @JsonProperty("working_days")
    private List<V1UpdateWarehouseFBSRequestWorkingDaysEnum> workingDays;
}
