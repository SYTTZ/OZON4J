package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 集团.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultData {

    /**
     * 子储存器在集群中.
     */
    @JsonProperty("fulfillments")
    private List<DataFulfillment> fulfillments;

    @JsonProperty("macrolocal_cluster")
    private DataMacrolocalCluster macrolocalCluster;
}
