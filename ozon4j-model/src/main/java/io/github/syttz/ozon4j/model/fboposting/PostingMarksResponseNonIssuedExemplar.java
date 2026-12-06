package io.github.syttz.ozon4j.model.fboposting;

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
public class PostingMarksResponseNonIssuedExemplar {

    /**
     * 标识器.
     */
    @JsonProperty("exemplar_id")
    private Long exemplarId;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
