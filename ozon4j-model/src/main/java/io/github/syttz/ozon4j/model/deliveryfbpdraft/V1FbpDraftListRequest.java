package io.github.syttz.ozon4j.model.deliveryfbpdraft;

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
public class V1FbpDraftListRequest {

    /**
     * 答案中的元素数量.
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 页面上最后值标识符. 完成第一个查询时,请将这个字段空置.
     */
    @JsonProperty("last_id")
    private Long lastId;
}
