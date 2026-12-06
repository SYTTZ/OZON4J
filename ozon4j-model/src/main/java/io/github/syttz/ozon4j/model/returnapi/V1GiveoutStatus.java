package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回货物状态: - {@code GIVEOUT_STATUS_UNSPECIFIED} 未确定,请支持. - {@code GIVEOUT_STATUS_CREATED} 创建. - {@code GIVEOUT_STATUS_APPROVED} 获批. - {@code GIVEOUT_STATUS_COMPLETED} 完成. - {@code GIVEOUT_STATUS_CANCELLED} 取消.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GiveoutStatus {

    // 文档中该对象没有声明任何字段（空对象）
}
