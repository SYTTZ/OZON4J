package io.github.syttz.ozon4j.model.productapi;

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
public class GetImportProductsInfoResponseResultItem {

    /**
     * 卖家系统中的商品标识符 条款. 字符字段最大长度是50个字符.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 产品创建或更新状态. 产品信息由行列处理. 参数可能的值: - {@code pending}  产品在行列中进行处理; - {@code imported}  产品成功上传; - {@code failed}  产品上传有错误; - {@code skipped}  产品没有更新,因为查询没有变化.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 很多错误.
     */
    @JsonProperty("errors")
    private List<V1ItemError> errors;
}
