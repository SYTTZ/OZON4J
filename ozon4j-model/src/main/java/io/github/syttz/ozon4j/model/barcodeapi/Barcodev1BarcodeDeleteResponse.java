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
public class Barcodev1BarcodeDeleteResponse {

    /**
     * 如果列表是空的,所有线索都能成功地被绑定.
     */
    @JsonProperty("errors")
    private List<Barcodev1BarcodeDeleteResponseErrors> errors;
}
