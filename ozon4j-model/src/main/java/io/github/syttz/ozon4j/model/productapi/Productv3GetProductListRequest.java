package io.github.syttz.ozon4j.model.productapi;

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
public class Productv3GetProductListRequest {

    @JsonProperty("filter")
    private Productv3GetProductListRequestFilter filter;

    /**
     * 页面上最后值的识别符. 在第一个查询时,请空置这个字段.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 页面上的值数量. 最少是1,最多是1000.
     */
    @JsonProperty("limit")
    private Long limit;
}
