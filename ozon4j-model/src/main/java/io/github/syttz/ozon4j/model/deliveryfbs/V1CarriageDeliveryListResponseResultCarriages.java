package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1CarriageDeliveryListResponseResultCarriages {

    /**
     * 运输的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 运输中的货物数量.
     */
    @JsonProperty("postings_count")
    private Integer postingsCount;

    /**
     * 运输中的量子数量.
     */
    @JsonProperty("quantum_count")
    private Integer quantumCount;

    /**
     * 要求的运输方式和日期的运输状态.
     */
    @JsonProperty("status")
    private String status;
}
