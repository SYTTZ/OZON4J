package io.github.syttz.ozon4j.model.returnapi;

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
public class Returnv1GiveoutInfoResponseArticleDetailsBarcode {

    /**
     * 条纹编码类型: - {@code BT_DATA_MATRIX} 控制标识 (KIZ); - {@code BT_SCAN_IT}  ScanIt条纹编码从标签; - {@code BT_LOZON_ID}, {@code BT_BARCODE} 条纹编码从标签.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 字符号的含义.
     */
    @JsonProperty("value")
    private String value;
}
