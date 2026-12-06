package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ReturnsCompanyFbsInfoResponse {

    /**
     * 关于停机点的信息.
     */
    @JsonProperty("drop_off_points")
    private List<ReturnsCompanyFbsInfoResponseDropOffPoints> dropOffPoints;

    /**
     * 标志着是否还有其他卖家希望回报的地点.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
