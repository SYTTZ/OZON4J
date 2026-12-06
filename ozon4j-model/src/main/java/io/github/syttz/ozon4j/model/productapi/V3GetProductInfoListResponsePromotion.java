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
public class V3GetProductInfoListResponsePromotion {

    /**
     * 如果股票已启动，则为 {@code true}
     */
    @JsonProperty("is_enabled")
    private Boolean isEnabled;

    @JsonProperty("type")
    private V3GetProductInfoListResponsePromotionType type;
}
