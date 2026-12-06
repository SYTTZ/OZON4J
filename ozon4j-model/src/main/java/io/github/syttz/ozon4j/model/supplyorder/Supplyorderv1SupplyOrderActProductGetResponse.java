package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActProductGetResponse {

    /**
     * 婚姻商品的清单.
     */
    @JsonProperty("skus_defects")
    private List<Supplyorderv1SupplyOrderActProductGetResponseSkusDefects> skusDefects;

    /**
     * 现在,我们正在做出交付.
     */
    @JsonProperty("supply_acts")
    private List<Supplyorderv1SupplyOrderActProductGetResponseSupplyActs> supplyActs;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
