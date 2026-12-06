package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeleteProductsResponseDeleteStatus {

    /**
     * 问题是问题处理过程中出现的原因.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 如果查询没有错误,并且商品被删除,
     */
    @JsonProperty("is_deleted")
    private Boolean isDeleted;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;
}
