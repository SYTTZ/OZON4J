package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 发货时间: - {@code GIVEOUT_DELIVERY_SCHEMA_UNSPECIFIED} 未确定,请支持. - {@code GIVEOUT_DELIVERY_SCHEMA_FBO}  FBO. - {@code GIVEOUT_DELIVERY_SCHEMA_FBS}  FBS.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GiveoutDeliverySchema {

    // 文档中该对象没有声明任何字段（空对象）
}
