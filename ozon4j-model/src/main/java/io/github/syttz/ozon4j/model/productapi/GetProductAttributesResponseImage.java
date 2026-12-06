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
public class GetProductAttributesResponseImage {

    /**
     * 如果图像是主要的,并且显示在商品卡上第一.，则为 {@code true}
     */
    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("index")
    private Long index;
}
