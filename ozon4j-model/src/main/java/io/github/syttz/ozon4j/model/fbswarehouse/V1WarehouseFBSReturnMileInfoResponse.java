package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFBSReturnMileInfoResponse {

    /**
     * 收藏的信息是返回一英里.
     */
    @JsonProperty("return_mile_settings")
    private List<WarehouseFBSReturnMileInfoResponseWarehouseReturnMileSettings> returnMileSettings;
}
