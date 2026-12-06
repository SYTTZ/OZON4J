package io.github.syttz.ozon4j.model.fbo;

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
public class V1GetSupplyOrderBundleResponse {

    /**
     * 货物在供应申请中列表.
     */
    @JsonProperty("items")
    private List<V1ItemResponse> items;

    /**
     * 申请中的商品数量.
     */
    @JsonProperty("total_count")
    private Integer totalCount;

    /**
     * 答案中没有所有商品返回的迹象: - {@code true}  给{@code last_id}的其他值做一个重复查询,以获得其余值; - {@code false} 答案包含了所有值的特征.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;
}
