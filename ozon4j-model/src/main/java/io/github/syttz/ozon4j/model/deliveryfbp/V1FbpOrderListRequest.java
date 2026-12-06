package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpOrderListRequest {

    /**
     * 交货量是负责任的.
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 页面上最后的货物标识符. 为了第一个查询,请空置这个字段.
     */
    @JsonProperty("last_id")
    private Long lastId;
}
