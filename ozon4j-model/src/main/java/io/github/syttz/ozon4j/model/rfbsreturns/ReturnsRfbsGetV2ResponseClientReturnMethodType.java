package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于回归方式的数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsRfbsGetV2ResponseClientReturnMethodType {

    /**
     * 现在,我们有个标识符.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 他们的名字.
     */
    @JsonProperty("name")
    private String name;
}
