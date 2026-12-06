package io.github.syttz.ozon4j.model.returnapi;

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
public class ReturnsCompanyFbsInfoResponseDropOffPoints {

    /**
     * 停机场的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 停车场的盒子数量.
     */
    @JsonProperty("box_count")
    private Integer boxCount;

    /**
     * 停机点的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 停机场的名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("pass_info")
    private ReturnsCompanyFbsInfoResponsePassinfo passInfo;

    /**
     * 货物到达的仓库的标识符.
     */
    @JsonProperty("place_id")
    private Long placeId;

    /**
     * 退货量在停车点.
     */
    @JsonProperty("returns_count")
    private Integer returnsCount;

    /**
     * 转移出货时间带从 UTC-0.
     */
    @JsonProperty("utc_offset")
    private String utcOffset;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("warehouses_ids")
    private List<Long> warehousesIds;
}
