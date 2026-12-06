package io.github.syttz.ozon4j.model.rfbsreturns;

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
public class V2ReturnsRfbsListRequest {

    @JsonProperty("filter")
    private V2ReturnsRfbsFilter filter;

    /**
     * 在页面上最后值的识别符 {@code return_id}.
     */
    @JsonProperty("last_id")
    private Integer lastId;

    /**
     * 答案中的数值.
     */
    @JsonProperty("limit")
    private Integer limit;
}
