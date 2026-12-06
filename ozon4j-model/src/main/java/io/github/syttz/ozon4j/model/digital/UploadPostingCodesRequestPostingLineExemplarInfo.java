package io.github.syttz.ozon4j.model.digital;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 注意：文档要求 `posting_number` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UploadPostingCodesRequestPostingLineExemplarInfo {

    /**
     * 数字商品代码列表.代码数量必须与{@code exemplar_qty}参数值相匹配.
     */
    @JsonProperty("exemplar_keys")
    private List<String> exemplarKeys;

    /**
     * 您将传递给买方的数字商品代码数量.&amp;lt;br&amp;gt;&amp;lt;br&amp;gt; 设置中的 {@code exemplar_qty }和 {@code not_available_exemplar_qty} 设置中的代码数量必须等于订单中的代码数量.
     */
    @JsonProperty("exemplar_qty")
    private Integer exemplarQty;

    /**
     * 您不能向买家传递的数字商品代码数量. &amp;lt;br&amp;gt;&amp;lt;br&amp;gt; 设置中的 {@code exemplar_qty }和 {@code not_available_exemplar_qty} 设置中的值数量应等于订单中的代码数量.
     */
    @JsonProperty("not_available_exemplar_qty")
    private Integer notAvailableExemplarQty;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
