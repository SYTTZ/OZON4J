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
public class RatingSummaryV1ResponseGroup {

    /**
     * 评级组的名称.
     */
    @JsonProperty("group_name")
    private String groupName;

    /**
     * 排名列表.
     */
    @JsonProperty("items")
    private List<V1RatingItem> items;
}
