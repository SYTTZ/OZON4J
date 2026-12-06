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
public class V2CargoesCreateInfoV2Response {

    @JsonProperty("errors")
    private V2CargoesCreateErrors errors;

    @JsonProperty("result")
    private CargoesCreateInfoV2ResponseResult result;

    @JsonProperty("status")
    private CargoesCreateInfoV2ResponseStatusEnum status;
}
