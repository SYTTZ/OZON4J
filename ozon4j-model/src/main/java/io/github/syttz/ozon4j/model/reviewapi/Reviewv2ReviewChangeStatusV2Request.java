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
public class Reviewv2ReviewChangeStatusV2Request {

    /**
     * 评论标识符的列表.
     */
    @JsonProperty("review_ids")
    private List<String> reviewIds;

    @JsonProperty("status")
    private Reviewv2ReviewChangeStatusV2RequestStatusEnum status;
}
