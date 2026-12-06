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
public class V1ReviewChangeStatusRequest {

    /**
     * 复习识别符的数组,从1到100.
     */
    @JsonProperty("review_ids")
    private List<String> reviewIds;

    /**
     * 退回状态: - {@code PROCESSED} 加工, - {@code UNPROCESSED} 未加工.
     */
    @JsonProperty("status")
    private String status;
}
