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
public class V2PostingFBSActGetPostingsRequest {

    /**
     * 文件标识符. 通过 [/v2/posting/fbs/act/list] (#operation/PostingAPI_FbsActList) 或 [/v1/carriage/create] (#operation/CarriageAPI_CarriageCreate) 获取参数值.
     */
    @JsonProperty("id")
    private Long id;
}
