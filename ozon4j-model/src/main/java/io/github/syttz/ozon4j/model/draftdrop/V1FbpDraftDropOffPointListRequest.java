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
public class V1FbpDraftDropOffPointListRequest {

    /**
     * 下一个页面号码.
     */
    @JsonProperty("next_page_number")
    private Integer nextPageNumber;

    /**
     * 页面上的元素数量.
     */
    @JsonProperty("page_size")
    private Integer pageSize;

    /**
     * 唯一的省份标识符.
     */
    @JsonProperty("province_uuid")
    private String provinceUuid;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
