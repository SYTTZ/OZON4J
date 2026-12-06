package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物位置信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsContainer {

    /**
     * 这就是货物位.
     */
    @JsonProperty("cargo_type")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsContainerCargoTypeEnum cargoType;

    /**
     * 仓库时钟带的货物站的创建日期.
     */
    @JsonProperty("container_date")
    private String containerDate;

    /**
     * 货物位置标识符.
     */
    @JsonProperty("container_id")
    private Long containerId;

    /**
     * 货物站号码.
     */
    @JsonProperty("container_number")
    private Integer containerNumber;
}
