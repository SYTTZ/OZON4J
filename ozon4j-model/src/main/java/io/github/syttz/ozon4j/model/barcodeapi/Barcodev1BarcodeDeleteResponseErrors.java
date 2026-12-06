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
public class Barcodev1BarcodeDeleteResponseErrors {

    /**
     * 没有解锁的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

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
     * 商品的标识符号,无法连接到的条码.
     */
    @JsonProperty("sku")
    private Long sku;
}
