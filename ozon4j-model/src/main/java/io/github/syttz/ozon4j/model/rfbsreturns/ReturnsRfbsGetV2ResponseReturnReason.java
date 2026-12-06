package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回原因的数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsRfbsGetV2ResponseReturnReason {

    /**
     * 原因的标识.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 标志着货物是否破产.
     */
    @JsonProperty("is_defect")
    private Boolean isDefect;

    /**
     * 描述原因.
     */
    @JsonProperty("name")
    private String name;
}
