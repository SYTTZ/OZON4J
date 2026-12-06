package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 答案语言: - {@code RU} 俄语, - {@code EN} 英语.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonLanguage {

    // 文档中该对象没有声明任何字段（空对象）
}
