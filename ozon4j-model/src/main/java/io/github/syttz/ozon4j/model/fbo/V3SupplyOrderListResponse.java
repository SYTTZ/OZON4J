package io.github.syttz.ozon4j.model.fbo;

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
public class V3SupplyOrderListResponse {

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在 {@code last_id} 参数中输入下列查询中的值.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("order_ids")
    private List<Long> orderIds;
}
