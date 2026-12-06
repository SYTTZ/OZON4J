package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsProductsCandidatesResponse {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private Long cursor;

    /**
     * 答案中只有部分值返回的迹象: - {@code true} 用新的 {@code cursor}参数进行重复查询,以获得其余值; - {@code false} 答案包含所有值.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 商品信息.
     */
    @JsonProperty("products")
    private List<V1SellerActionsProductsCandidatesResponseProduct> products;
}
