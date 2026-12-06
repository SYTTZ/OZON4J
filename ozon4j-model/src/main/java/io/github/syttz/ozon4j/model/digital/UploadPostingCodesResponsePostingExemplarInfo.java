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
public class UploadPostingCodesResponsePostingExemplarInfo {

    /**
     * 错误数字商品代码列表.
     */
    @JsonProperty("failed_exemplars")
    private List<PostingExemplarInfoExemplarError> failedExemplars;

    /**
     * 已被采用的数字商品代码数量.
     */
    @JsonProperty("received_qty")
    private Integer receivedQty;

    /**
     * 没有接受或传递的数字商品代码数量.
     */
    @JsonProperty("rejected_qty")
    private Integer rejectedQty;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
