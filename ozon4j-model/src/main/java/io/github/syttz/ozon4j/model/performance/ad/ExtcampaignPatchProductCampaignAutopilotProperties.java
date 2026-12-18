package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация о кампании. Обязательный параметр, если в параметре {@code productAutopilotStrategy} включена автостратегия.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignPatchProductCampaignAutopilotProperties {

    /**
     * Идентификатор категории.
     */
    @JsonProperty("categoryId")
    private Long categoryId;

    /**
     * Разрешение на автоматическое добавление товаров из категории, которая указана в {@code categoryId}, в кампании с автостратегией {@code MAX_VIEWS}
     */
    @JsonProperty("skuAddMode")
    private ExtcampaignPatchProductCampaignAutopilotPropertiesSkuAddMode skuAddMode;
}
