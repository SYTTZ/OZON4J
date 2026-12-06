package io.github.syttz.ozon4j.model.fbs;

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
public class V2FbsPostingProductCountrySetRequest {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 添加的国家两个字母的ISO_3166-1标准.可用生产国名单及其ISO代码可以通过 [/v2/posting/fbs/product/country/list](#operation/PostingAPI_ListCountryProductFbsPostingV2) 获取.
     */
    @JsonProperty("country_iso_code")
    private String countryIsoCode;
}
