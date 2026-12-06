package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1PostingFbsSplitResponse {

    @JsonProperty("parent_posting")
    private V1PostingFbsSplitResponsePostingParent parentPosting;

    /**
     * 列出了订单的货物列表.
     */
    @JsonProperty("postings")
    private List<V1PostingFbsSplitResponsePosting> postings;
}
