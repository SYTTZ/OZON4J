package io.github.syttz.ozon4j.model.draftpickup;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftPickUpProductValidateRequestSkuItem {

    /**
     * 货运单元数量
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 商品标识符  SKU
     */
    @JsonProperty("sku")
    private Long sku;
}
