package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V2PostingFBSGetBarcodeResponse {

    /**
     * 双色图像,有线码.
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
