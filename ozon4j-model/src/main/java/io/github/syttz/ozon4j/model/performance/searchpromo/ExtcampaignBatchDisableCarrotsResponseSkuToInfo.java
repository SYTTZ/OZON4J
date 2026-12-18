package io.github.syttz.ozon4j.model.performance.searchpromo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация об отключении продвижения по SKU товара.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignBatchDisableCarrotsResponseSkuToInfo {

    // 文档中该对象没有声明任何字段（空对象）
}
