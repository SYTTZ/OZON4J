package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 聊天人员的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3User {

    /**
     * 聊天员的标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 聊天参与者类型: - {@code Customer} 买家, - {@code Seller} 卖家, - {@code Crm} 系统消息, - {@code Courier} 快递员, - {@code Support} 支持, - {@code NotificationUser} 通知.
     */
    @JsonProperty("type")
    private String type;
}
