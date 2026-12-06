package io.github.syttz.ozon4j.model.barcodeapi;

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
public class V1AddBarcodeResult {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误的描述.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 没有连接的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 商品的标识符,无法绑定条码.
     */
    @JsonProperty("sku")
    private Long sku;
}
