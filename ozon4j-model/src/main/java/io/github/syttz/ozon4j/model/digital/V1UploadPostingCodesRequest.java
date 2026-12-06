package io.github.syttz.ozon4j.model.digital;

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
public class V1UploadPostingCodesRequest {

    /**
     * 数字商品代码数据
     */
    @JsonProperty("exemplars_by_sku")
    private List<UploadPostingCodesRequestPostingLineExemplarInfo> exemplarsBySku;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
