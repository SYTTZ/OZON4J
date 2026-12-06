package io.github.syttz.ozon4j.model.returnapi;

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
public class GiveoutInfoResponseArticleDetails {

    /**
     * 如果发货确认，则为 {@code true}
     */
    @JsonProperty("approved")
    private Boolean approved;

    /**
     * 商品的条码.
     */
    @JsonProperty("barcodes")
    private List<Returnv1GiveoutInfoResponseArticleDetailsBarcode> barcodes;

    @JsonProperty("delivery_schema")
    private V1GiveoutDeliverySchema deliverySchema;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家的标识符.
     */
    @JsonProperty("seller_id")
    private Long sellerId;

    @JsonProperty("type")
    private Returnv1GiveoutInfoResponseArticleDetailsTypeEnum type;
}
