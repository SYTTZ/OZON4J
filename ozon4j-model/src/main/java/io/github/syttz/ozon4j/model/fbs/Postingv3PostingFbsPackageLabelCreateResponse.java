package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv3PostingFbsPackageLabelCreateResponse {

    /**
     * 工作列表.
     */
    @JsonProperty("tasks")
    private List<Postingv3PostingFbsPackageLabelCreateResponseTasks> tasks;
}
