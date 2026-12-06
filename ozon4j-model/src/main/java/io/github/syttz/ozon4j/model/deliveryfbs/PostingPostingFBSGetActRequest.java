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
public class PostingPostingFBSGetActRequest {

    /**
     * 文件组件号码 (也是运输标识符) 从方法 [/v2/posting/fbs/act/create] (或 [/v1/carriage/create]) 运行/运行API_运输创建)
     */
    @JsonProperty("id")
    private Long id;
}
