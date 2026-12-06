package io.github.syttz.ozon4j.model.fboposting;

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
public class PostingMarksResponseIssuedExemplar {

    /**
     * 标识器.
     */
    @JsonProperty("exemplar_id")
    private Long exemplarId;

    /**
     * 标签名单,给买家的标签名单.
     */
    @JsonProperty("mandatory_marks")
    private List<String> mandatoryMarks;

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
