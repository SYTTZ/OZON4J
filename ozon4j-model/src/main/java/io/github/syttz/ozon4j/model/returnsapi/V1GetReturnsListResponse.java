package io.github.syttz.ozon4j.model.returnsapi;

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
public class V1GetReturnsListResponse {

    /**
     * 关于回归的信息.
     */
    @JsonProperty("returns")
    private List<GetReturnsListResponseReturnsItem> returns;

    /**
     * 如果卖家有其他回报，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
