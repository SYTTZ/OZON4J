package io.github.syttz.ozon4j.model.productapi;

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
public class Productv4GetProductAttributesV4Response {

    /**
     * 查询结果.
     */
    @JsonProperty("result")
    private List<Productv4GetProductAttributesV4ResponseResult> result;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在 {@code last_id} 参数中输入下列查询中的值.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 列表中的商品数量.
     */
    @JsonProperty("total")
    private Long total;
}
