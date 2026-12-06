package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 目的地存储器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Returnv1BoxGetByBarcodeResponseDestinationWarehouse {

    /**
     * 仓库标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private Returnv1BoxGetByBarcodeResponseDestinationWarehouseTypeEnum type;
}
