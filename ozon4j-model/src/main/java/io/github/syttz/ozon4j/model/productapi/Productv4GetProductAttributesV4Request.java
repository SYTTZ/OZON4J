package io.github.syttz.ozon4j.model.productapi;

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
public class Productv4GetProductAttributesV4Request {

    @JsonProperty("filter")
    private Productv4Filter filter;

    /**
     * 页面上最后值标识符. 完成第一个查询时,请将这个字段空置.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 根据该标准进行分类: - ZX100XZZ 在Ozon系统中的商品标识符分类; - {@code offer_id} 按商品条目分类; - {@code id} 按商品标识符分类; - {@code title} 按商品名称分类.
     */
    @JsonProperty("sort_by")
    private String sortBy;

    /**
     * 排序方向: - 随着增长的{@code asc},随着减少的{@code desc}.
     */
    @JsonProperty("sort_dir")
    private String sortDir;
}
