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
public class FbsPostingProductExemplarCreateOrGetV6ResponseProduct {

    /**
     * 关于本件的信息.
     */
    @JsonProperty("exemplars")
    private List<ProductExemplar> exemplars;

    /**
     * 如果有IMEI,则是{@code true}.
     */
    @JsonProperty("has_imei")
    private Boolean hasImei;

    /**
     * 标志着需要向产品和发货供货单货物海关申报号码 (GTC).
     */
    @JsonProperty("is_gtd_needed")
    private Boolean isGtdNeeded;

    /**
     * 需要传递珠宝的唯一标识号码 (UIN) 的标志.
     */
    @JsonProperty("is_jw_uin_needed")
    private Boolean isJwUinNeeded;

    /**
     * 标记必须传递的标志.
     */
    @JsonProperty("is_mandatory_mark_needed")
    private Boolean isMandatoryMarkNeeded;

    /**
     * 标志着可以填写"诚实标志"的标志.
     */
    @JsonProperty("is_mandatory_mark_possible")
    private Boolean isMandatoryMarkPossible;

    /**
     * 需要传递产品批发号码的标志.
     */
    @JsonProperty("is_rnpt_needed")
    private Boolean isRnptNeeded;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 它们的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 如果商品可以被入，则为 {@code true}
     */
    @JsonProperty("sealing_allowed")
    private Boolean sealingAllowed;

    /**
     * 如果权重的货物，则为 {@code true}
     */
    @JsonProperty("is_weight_needed")
    private Boolean isWeightNeeded;

    /**
     * 标本的最大重量.
     */
    @JsonProperty("weight_max")
    private Double weightMax;

    /**
     * 标本的最小重量.
     */
    @JsonProperty("weight_min")
    private Double weightMin;
}
