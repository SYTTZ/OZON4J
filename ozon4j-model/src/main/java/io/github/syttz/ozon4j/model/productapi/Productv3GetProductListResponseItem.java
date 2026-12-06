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
public class Productv3GetProductListResponseItem {

    /**
     * 货物在档案中.
     */
    @JsonProperty("archived")
    private Boolean archived;

    /**
     * 现在,我们有其他东西在FBO仓库里.
     */
    @JsonProperty("has_fbo_stocks")
    private Boolean hasFboStocks;

    /**
     * 现在,我们有其他东西在FBS的仓库里.
     */
    @JsonProperty("has_fbs_stocks")
    private Boolean hasFbsStocks;

    /**
     * 这是一件值得珍惜的东西.
     */
    @JsonProperty("is_discounted")
    private Boolean isDiscounted;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 量子列表.
     */
    @JsonProperty("quants")
    private List<Productv3GetProductListResponseItemQuant> quants;
}
