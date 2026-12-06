package io.github.syttz.ozon4j.model.receipt;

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
public class V1ReceiptsSellerListResponse {

    /**
     * 答案中没有所有记录返回的迹象: - {@code true} 使用新的 {@code page}参数进行重复查询,以获得其余值; - {@code false} 答案包含所有记录的支票.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 关于支票的信息.
     */
    @JsonProperty("receipts")
    private List<ReceiptsSellerListResponseReceipt> receipts;
}
