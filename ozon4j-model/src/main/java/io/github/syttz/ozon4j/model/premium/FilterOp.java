package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ZX100XZZ 比较操作: - {@code EQ} 等, - {@code GT} 大, - {@code GTE} 大或等, - {@code LT} 小, - {@code LTE} 小或等.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FilterOp {

    // 文档中该对象没有声明任何字段（空对象）
}
