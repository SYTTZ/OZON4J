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
public class Supplyorderv1SupplyOrderActProductGetResponseSupplyActs {

    /**
     * 文件的标识符.
     */
    @JsonProperty("act_id")
    private Long actId;

    /**
     * 商品的清单在文件中.
     */
    @JsonProperty("items")
    private List<Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItems> items;

    @JsonProperty("type")
    private Supplyorderv1SupplyOrderActProductGetResponseSupplyActsTypeEnum type;

    /**
     * 剩余的数量未被确定.
     */
    @JsonProperty("unidentified_quantity")
    private Integer unidentifiedQuantity;
}
