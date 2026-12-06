package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要向制造国转移的产品清单,货物海关申报号 (GTC),货物批发注册号 (RNPT),标记正确的ZNAK,其他标记或重量,以将货物转移到下一个状态.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3FbsPostingRequirementsV3 {

    /**
     * 需要改变制造国产品识别符 (SKU) 清单. 为了改变制造国,请使用 [/v2/posting/fbs/product/country/list](#operation/PostingAPI_ListCountryProductFbsPostingV2) 和 [/v2/posting/fbs/product/country/set](#operation/PostingAPI_SetCountryProductFbsPostingV2).
     */
    @JsonProperty("products_requiring_change_country")
    private List<Long> productsRequiringChangeCountry;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]向所有列出的商品供货单海关申报号码或没有号码的信息.
     */
    @JsonProperty("products_requiring_gtd")
    private List<Long> productsRequiringGtd;

    /**
     * 为了收集发货,请使用 [/v2/posting/fbs/product/country/set]#operation/PostingAPI_SetCountryProductFbsPostingV2 方式传递所有列出的商品的生产国信息.
     */
    @JsonProperty("products_requiring_country")
    private List<Long> productsRequiringCountry;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]来传递所有列表的商品的标记.
     */
    @JsonProperty("products_requiring_mandatory_mark")
    private List<Long> productsRequiringMandatoryMark;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]来传递所有上述商品的唯一标识号码.
     */
    @JsonProperty("products_requiring_jw_uin")
    private List<Long> productsRequiringJwUin;

    /**
     * 在收货之前,请通过 [/v6/fbs/posting/product/exemplar/set]#operation/PostingAPI_FbsPostingProductExemplarSetV6]输送所有列出的商品的商品的商品的商品的产品认证号码.
     */
    @JsonProperty("products_requiring_rnpt")
    private List<Long> productsRequiringRnpt;

    /**
     * 需要转移体重的商品列表.
     */
    @JsonProperty("products_requiring_weight")
    private List<Long> productsRequiringWeight;

    /**
     * 需要传递IMEI的商品标识符.
     */
    @JsonProperty("products_requiring_imei")
    private List<Long> productsRequiringImei;
}
