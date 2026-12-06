package io.github.syttz.ozon4j.model.draftdrop;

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
public class FbpDraftDropOffProvinceListResponseProvince {

    /**
     * 省的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 图上的点数.
     */
    @JsonProperty("points_count")
    private Integer pointsCount;

    /**
     * 唯一的省份标识符.
     */
    @JsonProperty("province_uuid")
    private String provinceUuid;
}
