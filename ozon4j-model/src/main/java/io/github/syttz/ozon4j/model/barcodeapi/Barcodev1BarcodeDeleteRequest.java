package io.github.syttz.ozon4j.model.barcodeapi;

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
public class Barcodev1BarcodeDeleteRequest {

    /**
     * 一个需要解锁的行码和商品.
     */
    @JsonProperty("barcodes")
    private List<Barcodev1BarcodeDeleteRequestBarcodes> barcodes;
}
