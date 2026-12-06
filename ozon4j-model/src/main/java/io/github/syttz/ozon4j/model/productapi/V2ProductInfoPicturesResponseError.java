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
public class V2ProductInfoPicturesResponseError {

    /**
     * 错误的描述.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 照片的链接.
     */
    @JsonProperty("url")
    private String url;
}
