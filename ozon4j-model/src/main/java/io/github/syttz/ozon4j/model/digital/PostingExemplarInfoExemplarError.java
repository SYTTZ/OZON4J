package io.github.syttz.ozon4j.model.digital;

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
public class PostingExemplarInfoExemplarError {

    /**
     * 数字商品代码的含义.
     */
    @JsonProperty("key")
    private String key;

    /**
     * 错误的文字.
     */
    @JsonProperty("message")
    private String message;
}
