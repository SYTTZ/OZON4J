package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回身份数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2ReturnsRfbsGetV2ResponseState {

    /**
     * 现在,我们有个问题.
     */
    @JsonProperty("state")
    private String state;

    /**
     * 俄罗斯语的地位名称.
     */
    @JsonProperty("state_name")
    private String stateName;
}
