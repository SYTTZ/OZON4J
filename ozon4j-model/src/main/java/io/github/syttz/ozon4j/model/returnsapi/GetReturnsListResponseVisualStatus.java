package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 退出状态.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListResponseVisualStatus {

    /**
     * 返回标识符.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 返回状态的名称.
     */
    @JsonProperty("display_name")
    private String displayName;

    /**
     * 返回状态的系统名称.
     */
    @JsonProperty("sys_name")
    private String sysName;
}
