package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseFbsPickUpHistoryListResponseResult {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 运输历史.
     */
    @JsonProperty("history")
    private List<WarehouseFbsPickUpHistoryListResponseHistoryEntity> history;
}
