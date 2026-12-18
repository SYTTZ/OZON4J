package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Тип оплаты
 *
 * Тип оплаты:
 * - `CPC` — за клики,
 * - `CPM` — за показы,
 * - `CPO` — за заказы.
 * 
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CamptypeCampaignTypeInList {

    // 文档中该对象没有声明任何字段（空对象）
}
