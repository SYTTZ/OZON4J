package io.github.syttz.ozon4j.model.deliveryfbpdraft;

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
public class FbpWarehouseListResponseWarehouse {

    @JsonProperty("address_detailing")
    private FbpWarehouseListResponseAddressDetailing addressDetailing;

    /**
     * 仓库标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果债券仓库，则为 {@code true}
     */
    @JsonProperty("is_bonded")
    private Boolean isBonded;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 合作伙伴的姓名.
     */
    @JsonProperty("partner_name")
    private String partnerName;

    /**
     * 供货单方式.
     */
    @JsonProperty("supply_types")
    private List<Integer> supplyTypes;

    /**
     * 储备区的钟带.
     */
    @JsonProperty("timezone_name")
    private String timezoneName;
}
