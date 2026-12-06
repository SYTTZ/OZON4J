package io.github.syttz.ozon4j.model.fbsr;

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
public class V5FbsPostingProductExemplarStatusV5Response {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<V5FbsPostingProductExemplarStatusV5ResponseProduct> products;

    /**
     * 检查状态和组装可用性: - {@code ship_available} 组装可用; - {@code ship_not_available} 组装不可; - {@code validation_in_process} 复印件在检查中; - {@code update_available} 编辑有关复印件的信息可用; - {@code update_not_available} 编辑有关复印件的信息不可.
     */
    @JsonProperty("status")
    private String status;
}
