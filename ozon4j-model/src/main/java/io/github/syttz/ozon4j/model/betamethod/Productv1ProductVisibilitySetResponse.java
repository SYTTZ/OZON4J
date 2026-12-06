package io.github.syttz.ozon4j.model.betamethod;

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
public class Productv1ProductVisibilitySetResponse {

    /**
     * 商品可见性信息.
     */
    @JsonProperty("items")
    private List<Productv1ProductVisibilitySetResponseItems> items;

    /**
     * 商品是错误的.
     */
    @JsonProperty("items_errors")
    private List<Productv1ProductVisibilitySetResponseItemsErrors> itemsErrors;
}
