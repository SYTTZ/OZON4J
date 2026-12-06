package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 结果是传输盒子数量.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv3PostingMultiBoxQtySetV3ResponseResult {

    /**
     * 变换可能的值: - {@code true}  值已成功传输. - {@code false} 传输时出现错误. 再试.
     */
    @JsonProperty("result")
    private Boolean result;
}
