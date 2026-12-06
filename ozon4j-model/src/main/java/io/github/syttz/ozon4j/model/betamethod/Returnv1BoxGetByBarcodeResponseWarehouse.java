package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于仓库的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Returnv1BoxGetByBarcodeResponseWarehouse {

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
}
