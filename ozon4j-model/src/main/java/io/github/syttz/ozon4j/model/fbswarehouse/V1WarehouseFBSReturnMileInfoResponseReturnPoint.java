package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于回归点的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseFBSReturnMileInfoResponseReturnPoint {

    /**
     * 返回点的地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("coordinates")
    private V1WarehouseFBSReturnMileInfoResponseCoordinates coordinates;

    /**
     * 返回点的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 返回点的名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private V1WarehouseFBSReturnMileInfoResponseReturnPointTypeEnum type;

    /**
     * 时间带从UTC-0移动到分钟.
     */
    @JsonProperty("utc_offset")
    private Integer utcOffset;

    /**
     * 返回站的工作日.
     */
    @JsonProperty("working_days")
    private List<V1WarehouseFBSReturnMileInfoResponseWorkingDays> workingDays;
}
