package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 更多信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListResponseAdditionalInfo {

    /**
     * 如果返回将打开，则为 {@code true}
     */
    @JsonProperty("is_opened")
    private Boolean isOpened;

    /**
     * 如果返回是超级经济体的商品，则为 {@code true}
     */
    @JsonProperty("is_super_econom")
    private Boolean isSuperEconom;
}
