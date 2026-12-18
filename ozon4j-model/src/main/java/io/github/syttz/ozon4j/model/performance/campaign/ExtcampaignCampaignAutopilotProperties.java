package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация о кампании. Возвращается, если в параметре {@code productAutopilotStrategy} включена стратегия.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignCampaignAutopilotProperties {

    /**
     * Идентификатор категории.
     */
    @JsonProperty("categoryId")
    private Long categoryId;

    /**
     * Разрешение на автоматическое добавление товаров категории, указанной в {@code categoryId}, в кампании со стратегией {@code MAX_VIEWS}
     */
    @JsonProperty("skuAddMode")
    private ExtcampaignCampaignAutopilotPropertiesSkuAddMode skuAddMode;
}
