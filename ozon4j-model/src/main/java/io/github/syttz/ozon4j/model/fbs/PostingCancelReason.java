package io.github.syttz.ozon4j.model.fbs;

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
public class PostingCancelReason {

    /**
     * 取消的原因的标识.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 取消发货结果. {@code true},如果请求可取消.
     */
    @JsonProperty("is_available_for_cancellation")
    private Boolean isAvailableForCancellation;

    /**
     * 类目名称.
     */
    @JsonProperty("title")
    private String title;

    /**
     * 发货取消的发起者: - {@code buyer} 买家, - {@code seller} 卖家.
     */
    @JsonProperty("type_id")
    private String typeId;
}
