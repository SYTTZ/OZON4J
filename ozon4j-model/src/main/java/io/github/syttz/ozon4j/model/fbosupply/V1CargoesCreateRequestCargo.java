package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1CargoesCreateRequestCargo {

    /**
     * 唯一的重货位置识别密钥.
     */
    @JsonProperty("key")
    private String key;

    @JsonProperty("value")
    private V1CargoesCreateRequestCargoValue value;
}
