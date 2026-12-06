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
public class V1GiveoutGetPNGResponse {

    /**
     * 编码的 PNG文件是 Base64编码中的条码.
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
