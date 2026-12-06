package io.github.syttz.ozon4j.model.fboposting;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1PostingCancelStatusResponse {

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private List<String> postingNumber;

    /**
     * 取消发货的状态: - {@code Подтверждена}, - {@code На подтверждении}, - {@code Отклонена}, - {@code Ожидает обработки}.
     */
    @JsonProperty("state")
    private String state;
}
