package io.github.syttz.ozon4j.model.betamethod;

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
public class Productv1ProductMismatchesListResponseResultMismatches {

    /**
     * 具有不一致的特征标识符列表.
     */
    @JsonProperty("attribute_ids")
    private List<Long> attributeIds;

    /**
     * 没有任何证据.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 描述不符合的情况.
     */
    @JsonProperty("mismatch_text")
    private String mismatchText;
}
