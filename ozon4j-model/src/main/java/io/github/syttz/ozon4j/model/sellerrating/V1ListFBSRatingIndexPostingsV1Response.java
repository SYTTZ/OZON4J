package io.github.syttz.ozon4j.model.sellerrating;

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
public class V1ListFBSRatingIndexPostingsV1Response {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 影响了索引的发送.
     */
    @JsonProperty("errors")
    private List<ListFBSRatingIndexPostingsV1ResponseError> errors;

    /**
     * 如果不是所有发送都回来了，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
