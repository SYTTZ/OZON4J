package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 发射线索.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsBarcodes {

    /**
     * 标记上下面的行号码.
     */
    @JsonProperty("lower_barcode")
    private String lowerBarcode;

    /**
     * 标记上面的行码.
     */
    @JsonProperty("upper_barcode")
    private String upperBarcode;
}
