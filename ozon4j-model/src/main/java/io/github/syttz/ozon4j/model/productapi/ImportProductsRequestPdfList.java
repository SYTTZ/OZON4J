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
public class ImportProductsRequestPdfList {

    /**
     * 文件的索引是存储器中的文件,
     */
    @JsonProperty("index")
    private Long index;

    /**
     * 文件的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 文件的地址.
     */
    @JsonProperty("src_url")
    private String srcUrl;
}
