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
public class V2CarriageDeliveryListV2Response {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 如果没有所有送货方式都回来，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 交货方式的列表.
     */
    @JsonProperty("methods")
    private List<CarriageDeliveryListV2ResponseDeliveryMethod> methods;
}
