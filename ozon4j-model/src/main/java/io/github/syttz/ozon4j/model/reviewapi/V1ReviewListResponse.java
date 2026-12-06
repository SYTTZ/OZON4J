package io.github.syttz.ozon4j.model.reviewapi;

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
public class V1ReviewListResponse {

    /**
     * 如果不是所有回复都回复了，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 页面上最后回复的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 关于回复的信息.
     */
    @JsonProperty("reviews")
    private List<ReviewListResponseReview> reviews;
}
