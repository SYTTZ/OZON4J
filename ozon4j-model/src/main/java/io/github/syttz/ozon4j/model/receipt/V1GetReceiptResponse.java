package io.github.syttz.ozon4j.model.receipt;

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
public class V1GetReceiptResponse {

    /**
     * 文件是双代表的支票.
     */
    @JsonProperty("content")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private byte[] content;
}
