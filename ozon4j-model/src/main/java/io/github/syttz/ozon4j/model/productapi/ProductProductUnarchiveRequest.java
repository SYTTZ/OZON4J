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
public class ProductProductUnarchiveRequest {

    /**
     * 产品标识符列表在Ozon系统中  {@code product_id}.您可以一次转移到100个标识符.每天可以从档案中恢复自动存档的最多100个产品.
     */
    @JsonProperty("product_id")
    private List<Long> productId;
}
