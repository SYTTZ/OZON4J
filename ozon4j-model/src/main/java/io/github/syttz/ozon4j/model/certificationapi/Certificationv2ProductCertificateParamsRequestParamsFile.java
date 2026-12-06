package io.github.syttz.ozon4j.model.certificationapi;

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
public class Certificationv2ProductCertificateParamsRequestParamsFile {

    /**
     * 文件是Base64编码的.
     */
    @JsonProperty("file_content")
    private String fileContent;

    /**
     * 文件名称是{@code .jpg},{@code .jpeg},{@code .png}或{@code .pdf}扩展的文件.
     */
    @JsonProperty("name")
    private String name;
}
