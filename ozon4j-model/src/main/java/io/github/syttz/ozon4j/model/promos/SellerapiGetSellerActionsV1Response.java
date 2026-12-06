package io.github.syttz.ozon4j.model.promos;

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
public class SellerapiGetSellerActionsV1Response {

    /**
     * 查询结果.
     */
    @JsonProperty("result")
    private List<GetSellerActionsV1ResponseAction> result;
}
