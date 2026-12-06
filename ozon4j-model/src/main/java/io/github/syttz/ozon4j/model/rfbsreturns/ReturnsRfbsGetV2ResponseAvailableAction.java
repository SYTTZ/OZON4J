package io.github.syttz.ozon4j.model.rfbsreturns;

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
public class ReturnsRfbsGetV2ResponseAvailableAction {

    /**
     * 行动标识符.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 行动的名称.
     */
    @JsonProperty("name")
    private String name;
}
