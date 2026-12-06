package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于原始发货信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1PostingFbsSplitResponsePostingParent {

    /**
     * 首发号码.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<V1ProductFbsSplit> products;
}
