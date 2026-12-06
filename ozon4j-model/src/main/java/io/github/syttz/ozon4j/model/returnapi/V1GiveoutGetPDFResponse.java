package io.github.syttz.ozon4j.model.returnapi;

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
public class V1GiveoutGetPDFResponse {

    /**
     * 编码的PDF文件是Base64编码的.
     */
    @JsonProperty("file_content")
    private String fileContent;

    /**
     * 文件的名称.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * 文件类型.
     */
    @JsonProperty("content_type")
    private String contentType;
}
