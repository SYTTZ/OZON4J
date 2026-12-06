package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于通行的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsCompanyFbsInfoResponsePassinfo {

    /**
     * 停机场的入口数量.
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 标志着我们是否需要到达停机点的许可证.
     */
    @JsonProperty("is_required")
    private Boolean isRequired;
}
