package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 标签的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CargoesLabelGetResponseResult {

    /**
     * 标签文件的身份标识符.
     *
     * 已废弃
     */
    @JsonProperty("file_guid")
    private String fileGuid;

    /**
     * 链接到标签的PDF文件.
     */
    @JsonProperty("file_url")
    private String fileUrl;
}
