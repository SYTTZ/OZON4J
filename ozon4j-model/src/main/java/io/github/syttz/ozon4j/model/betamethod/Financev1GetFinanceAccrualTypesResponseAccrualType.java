package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于收费的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualTypesResponseAccrualType {

    /**
     * 计算的描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 计算标识器.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 计算的名称.
     */
    @JsonProperty("name")
    private String name;
}
