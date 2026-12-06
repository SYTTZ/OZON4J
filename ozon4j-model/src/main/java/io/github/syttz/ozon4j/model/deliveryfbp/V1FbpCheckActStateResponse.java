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
public class V1FbpCheckActStateResponse {

    /**
     * 收录文件的引用.
     */
    @JsonProperty("cdn_url")
    private String cdnUrl;

    @JsonProperty("error")
    private FbpCheckActStateResponseErrorReason error;

    @JsonProperty("status")
    private V1FbpCheckActStateResponseStatus status;
}
