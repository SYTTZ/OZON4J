package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 方法的答案分化.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsCompanyFbsInfoRequestPagination {

    /**
     * 页面上最后一个落后点的标识符. 对于第一个查询,请空放这个字段.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 每页面的点数量. 最多是500.
     */
    @JsonProperty("limit")
    private Integer limit;
}
