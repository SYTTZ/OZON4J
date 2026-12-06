package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1AssemblyFbsPostingListResponsePosting {

    /**
     * 选号表的代码.
     */
    @JsonProperty("assembly_code")
    private String assemblyCode;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<V1AssemblyFbsPostingListResponsePostingProduct> products;
}
