package io.github.syttz.ozon4j.model.supplierapi;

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
public class V2InvoiceCreateOrUpdateV2Response {

    /**
     * 这是一种方法的结果.
     */
    @JsonProperty("result")
    private Boolean result;
}
