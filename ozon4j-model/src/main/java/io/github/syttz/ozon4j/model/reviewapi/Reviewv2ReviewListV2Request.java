package io.github.syttz.ozon4j.model.reviewapi;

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
public class Reviewv2ReviewListV2Request {

    @JsonProperty("filters")
    private Reviewv2ReviewListV2RequestFilters filters;

    /**
     * 答复的最后回复的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 答案的回复数量.
     *
     * 取值范围：最小值 20，最大值 100。
     */
    @JsonProperty("limit")
    private Integer limit;

    @JsonProperty("sort_dir")
    private Reviewv2ReviewListV2RequestSortDirEnum sortDir;
}
