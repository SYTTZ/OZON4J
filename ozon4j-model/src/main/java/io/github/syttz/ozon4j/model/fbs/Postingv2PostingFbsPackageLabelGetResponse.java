package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv2PostingFbsPackageLabelGetResponse {

    @JsonProperty("error")
    private Postingv2PostingFbsPackageLabelGetResponseError error;

    /**
     * 链接到一个标签文件.
     */
    @JsonProperty("file_url")
    private String fileUrl;

    @JsonProperty("status")
    private Postingv2PostingFbsPackageLabelGetResponseStatus status;
}
