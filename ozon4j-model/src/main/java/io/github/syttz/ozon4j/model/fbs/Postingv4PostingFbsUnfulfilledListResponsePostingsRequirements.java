package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要更多信息的商品. 为了将发货转移到下列状态,请输送: - 制造国; - 货物海关申报号码 (GTC); - 货物批发注册号码 (RNPT); - 标记 诚信标志; - 其他标记; - 权重.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsRequirements {

    /**
     * 需要改变制造国产品识别符 (SKU) 清单. 为了改变制造国,请使用[/v2/posting/fbs/product/country/list](#operation/PostingAPI_ListCountryProductFbsPostingV2) 和[/v2/posting/fbs/product/country/set](#operation/PostingAPI_SetCountryProductFbsPostingV2).
     */
    @JsonProperty("products_requiring_change_country")
    private List<Long> productsRequiringChangeCountry;

    /**
     * 为了收集发货,请通过 [/v2/posting/fbs/product/country/set]#operation/PostingAPI_SetCountryProductFbsPostingV2传输所有列出的商品的生产国信息. 查看
     */
    @JsonProperty("products_requiring_country")
    private List<Long> productsRequiringCountry;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]向所有列出的商品供货单货物海关申报号码或没有号码的信息.
     */
    @JsonProperty("products_requiring_gtd")
    private List<Long> productsRequiringGtd;

    /**
     * 需要传递IMEI的商品标识符.
     */
    @JsonProperty("products_requiring_imei")
    private List<Long> productsRequiringImei;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]传递所有这些商品的商品.
     */
    @JsonProperty("products_requiring_jw_uin")
    private List<Long> productsRequiringJwUin;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]来传递所有列表的商品的标记.
     */
    @JsonProperty("products_requiring_mandatory_mark")
    private List<Long> productsRequiringMandatoryMark;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set] (#operation/PostingAPI_FbsPostingProductExemplarSetV6) 提交所有列出的商品的商品标识符 (SKU) 清单.
     */
    @JsonProperty("products_requiring_rnpt")
    private List<Long> productsRequiringRnpt;

    /**
     * 需要转移体重的商品列表.
     */
    @JsonProperty("products_requiring_weight")
    private List<Long> productsRequiringWeight;
}
