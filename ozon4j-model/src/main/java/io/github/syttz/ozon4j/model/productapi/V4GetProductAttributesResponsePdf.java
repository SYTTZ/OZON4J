package io.github.syttz.ozon4j.model.productapi;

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
public class V4GetProductAttributesResponsePdf {

    /**
     * 访问PDF文件的路径.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * 文件的名称.
     */
    @JsonProperty("name")
    private String name;
}
