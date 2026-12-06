package io.github.syttz.ozon4j.model.categoryapi;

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
public class V1GetAttributeValuesResponseDictionaryValue {

    /**
     * 标识符的值.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 更多的描述.
     */
    @JsonProperty("info")
    private String info;

    /**
     * 照片的链接.
     */
    @JsonProperty("picture")
    private String picture;

    /**
     * 商品的特征意义.
     */
    @JsonProperty("value")
    private String value;
}
