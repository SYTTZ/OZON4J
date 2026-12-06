package io.github.syttz.ozon4j.model.fbsr;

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
public class Fbsv4FbsPostingShipV4Request {

    /**
     * 每个包装都包含了订单分类的货物列表.
     */
    @JsonProperty("packages")
    private List<FbsPostingShipV4RequestPackage> packages;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    @JsonProperty("with")
    private FbsPostingShipV4RequestWith with;
}
