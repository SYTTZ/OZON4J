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
public class V1PostingFbsTraceableSplitResponsePosting {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 标志表明货物可能可追踪: - {@code true} 发货被认为可以追踪到目前为止.
     */
    @JsonProperty("potential_blr_traceable")
    private Boolean potentialBlrTraceable;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<PostingFbsTraceableSplitResponsePostingProduct> products;
}
