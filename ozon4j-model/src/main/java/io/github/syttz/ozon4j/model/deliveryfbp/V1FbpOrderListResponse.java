package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpOrderListResponse {

    /**
     * 如果没有全部的货物回复，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 货物.
     */
    @JsonProperty("items")
    private List<V1FbpOrderListResponseItem> items;

    /**
     * 页面上最后一次交货的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;
}
