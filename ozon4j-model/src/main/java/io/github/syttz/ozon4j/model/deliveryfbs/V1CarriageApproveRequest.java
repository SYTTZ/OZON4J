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
public class V1CarriageApproveRequest {

    /**
     * 运输标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 货运接口数量. 如果您连接到信托接口,请使用这个设置,然后通过信托接口发货. 如果您没有连接到信托接口,请错过这个设置.
     */
    @JsonProperty("containers_count")
    private Integer containersCount;
}
