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
public class V2ReturnsRfbsGetRequest {

    /**
     * 返回申请的标识符. 通过 [/v2/returns/rfbs/list](#operation/RFBSReturnsAPI_ReturnsRfbsListV2) 获取.
     */
    @JsonProperty("return_id")
    private Long returnId;
}
