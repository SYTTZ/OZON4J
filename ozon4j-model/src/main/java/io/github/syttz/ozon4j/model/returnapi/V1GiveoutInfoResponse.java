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
public class V1GiveoutInfoResponse {

    /**
     * 商品的商品.
     */
    @JsonProperty("articles")
    private List<GiveoutInfoResponseArticleDetails> articles;

    /**
     * 运输标识符.
     */
    @JsonProperty("giveout_id")
    private Long giveoutId;

    @JsonProperty("giveout_status")
    private V1GiveoutStatus giveoutStatus;

    /**
     * 仓库的地址.
     */
    @JsonProperty("warehouse_address")
    private String warehouseAddress;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
