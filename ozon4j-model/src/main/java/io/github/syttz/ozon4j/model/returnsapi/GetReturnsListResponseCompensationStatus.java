package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 补偿状况.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListResponseCompensationStatus {

    /**
     * 标识符.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 状态名称: - 被发送补偿, - 你收到了补偿, - 补偿取消, - 你已经退除补偿.
     */
    @JsonProperty("display_name")
    private String displayName;

    /**
     * 系统名称: - {@code Sent} 发送; - {@code Received} 获取; - {@code Canceled} 取消; - {@code DecompensationSent} 进行解偿.
     */
    @JsonProperty("sys_name")
    private String sysName;
}
