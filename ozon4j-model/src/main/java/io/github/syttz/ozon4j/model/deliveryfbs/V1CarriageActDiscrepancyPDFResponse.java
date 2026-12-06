package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class V1CarriageActDiscrepancyPDFResponse {

    /**
     * 文件内容是二进制的.
     */
    @JsonProperty("content")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private byte[] content;

    /**
     * 文件的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 文件类型.
     */
    @JsonProperty("type")
    private String type;
}
