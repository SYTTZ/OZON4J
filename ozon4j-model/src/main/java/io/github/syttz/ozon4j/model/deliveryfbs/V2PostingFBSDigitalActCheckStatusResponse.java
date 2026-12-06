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
public class V2PostingFBSDigitalActCheckStatusResponse {

    /**
     * 文件组件任务号码.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 文件形成状态: - {@code FORMING} 尚未完成, - {@code FORMED} 成功形成, - {@code CONFIRMED} 被Ozon签署, - {@code CONFIRMED_WITH_MISMATCH} 被Ozon签署, - {@code NOT_FOUND} 文件未找到, - {@code UNKNOWN_ERROR} 发生错误.
     */
    @JsonProperty("status")
    private String status;
}
