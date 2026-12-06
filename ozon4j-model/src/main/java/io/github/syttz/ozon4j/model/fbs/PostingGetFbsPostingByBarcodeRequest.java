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
public class PostingGetFbsPostingByBarcodeRequest {

    /**
     * 通过使用 [/v3/posting/fbs/get] () 方法获得发送码,在 {@code barcodes}或 {@code scanit} 参数中获得发送码. 查看
     */
    @JsonProperty("barcode")
    private String barcode;
}
