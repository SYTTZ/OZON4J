package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 对于{@code integration_type_flow = hybrid_3pl_tracking},如果是{@code null}值,则无法获取信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsSortingCenter {

    /**
     * 排序中心的代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 排序中心的名称.
     */
    @JsonProperty("name")
    private String name;
}
