package io.github.syttz.ozon4j.model.selleractions;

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
public class SellerActionsListResponseAction {

    /**
     * 股票的标识符.
     */
    @JsonProperty("action_id")
    private Long actionId;

    @JsonProperty("action_parameters")
    private ActionParameter actionParameters;

    /**
     * 如果您可以删除该类目，则为 {@code true}
     */
    @JsonProperty("allow_delete")
    private Boolean allowDelete;

    /**
     * 链接到高光.
     */
    @JsonProperty("highlight_url")
    private String highlightUrl;

    /**
     * 如果操作可以编辑，则为 {@code true}
     */
    @JsonProperty("is_editable")
    private Boolean isEditable;

    /**
     * 如果股票增加了至少1件商品，则为 {@code true}
     */
    @JsonProperty("is_participated")
    private Boolean isParticipated;

    /**
     * 如果股票已启动，则为 {@code true}
     */
    @JsonProperty("is_turn_on")
    private Boolean isTurnOn;

    /**
     * 股票中的商品总数.
     */
    @JsonProperty("sku_count")
    private Long skuCount;
}
