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
public class V1PostingMarksResponse {

    /**
     * 列出了错误的发送标识符.
     */
    @JsonProperty("invalid_postings")
    private List<String> invalidPostings;

    /**
     * 给买家发放的商品.
     */
    @JsonProperty("issued_exemplars")
    private List<PostingMarksResponseIssuedExemplar> issuedExemplars;

    /**
     * 没有向买家发放的商品.
     */
    @JsonProperty("non_issued_exemplars")
    private List<PostingMarksResponseNonIssuedExemplar> nonIssuedExemplars;
}
