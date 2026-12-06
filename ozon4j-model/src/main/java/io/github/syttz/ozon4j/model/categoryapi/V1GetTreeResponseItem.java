package io.github.syttz.ozon4j.model.categoryapi;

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
public class V1GetTreeResponseItem {

    /**
     * 类目标识符.
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 类目名称.
     */
    @JsonProperty("category_name")
    private String categoryName;

    /**
     * 树是个小类型的树.
     */
    @JsonProperty("children")
    private List<V1GetTreeResponseItem> children;

    /**
     * 如果您不能在该类目中创建产品.，则为 {@code true}
     */
    @JsonProperty("disabled")
    private Boolean disabled;

    /**
     * 商品类型标识符.
     */
    @JsonProperty("type_id")
    private Long typeId;

    /**
     * 商品类型名称.
     */
    @JsonProperty("type_name")
    private String typeName;
}
