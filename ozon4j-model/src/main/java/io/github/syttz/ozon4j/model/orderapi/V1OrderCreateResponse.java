package io.github.syttz.ozon4j.model.orderapi;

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
public class V1OrderCreateResponse {

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 发送.
     */
    @JsonProperty("postings")
    private List<String> postings;
}
