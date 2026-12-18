package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Состояние кампании
 *
 * Состояние кампании:
 * - `CAMPAIGN_STATE_RUNNING` — активная кампания;
 * - `CAMPAIGN_STATE_PLANNED` — кампания, сроки проведения которой ещё не наступили;
 * - `CAMPAIGN_STATE_STOPPED` — кампания, приостановленная из-за нехватки бюджета;
 * - `CAMPAIGN_STATE_INACTIVE` — кампания, остановленная владельцем;
 * - `CAMPAIGN_STATE_ARCHIVED` — архивная кампания;
 * - `CAMPAIGN_STATE_MODERATION_DRAFT` — отредактированная кампания до отправки на модерацию;
 * - `CAMPAIGN_STATE_MODERATION_IN_PROGRESS` — кампания, отправленная на модерацию;
 * - `CAMPAIGN_STATE_MODERATION_FAILED` — кампания, непрошедшая модерацию;
 * - `CAMPAIGN_STATE_FINISHED` — кампания завершена, дата окончания в прошлом, такую кампанию нельзя изменить, можно
 * только клонировать или создать новую.
 * 
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignCampaignState {

    // 文档中该对象没有声明任何字段（空对象）
}
