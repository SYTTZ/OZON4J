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
public class V1FbpGetLabelResponse {

    /**
     * 标签的链接.
     */
    @JsonProperty("label_url")
    private String labelUrl;

    @JsonProperty("state")
    private FbpGetLabelResponseLabelCreationStateTypeEnum state;
}
