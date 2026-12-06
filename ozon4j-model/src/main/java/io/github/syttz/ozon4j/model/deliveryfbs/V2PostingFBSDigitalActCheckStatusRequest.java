package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V2PostingFBSDigitalActCheckStatusRequest {

    /**
     * 文件组件号码 (也是运输标识符) 从 [POST /v2/posting/fbs/act/create]#operation/PostingAPI_PostingFBSActCreate) 方法.
     */
    @JsonProperty("id")
    private Long id;
}
