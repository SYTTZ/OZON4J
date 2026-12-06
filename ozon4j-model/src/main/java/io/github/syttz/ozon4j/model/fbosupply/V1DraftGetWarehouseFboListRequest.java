package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1DraftGetWarehouseFboListRequest {

    /**
     * 交付类型: - {@code CREATE_TYPE_CROSSDOCK} 跨道кинг, - {@code CREATE_TYPE_DIRECT} 直线.
     */
    @JsonProperty("filter_by_supply_type")
    private List<V1CreateType> filterBySupplyType;

    /**
     * 根据仓仓库名称称搜索.
     *
     * 长度：至少 4 个字符。
     */
    @JsonProperty("search")
    private String search;
}
