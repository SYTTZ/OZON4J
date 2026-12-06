package io.github.syttz.ozon4j.model.notification;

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
public class Notificationv1UpdateNotificationRequest {

    /**
     * 查看一个 URL 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 通知类型: - {@code TYPE_NEW_MESSAGE} 聊天中新消息; - {@code TYPE_UPDATE_MESSAGE} 聊天中消息的变化; - {@code TYPE_MESSAGE_READ} 您的消息被买家或支持阅读; - {@code TYPE_CHAT_CLOSED} 聊天关闭; - {@code TYPE_NEW_POSTING} 新发送; - {@code TYPE_POSTING_CANCELLED} 取消发送; - {@code TYPE_STATE_CHANGED} 改变发送状态; - {@code TYPE_DELIVERY_DATE_CHANGED} 改变发送交付日期; - {@code TYPE_CUTOFF_DATE_CHANGED}  改变发货日期; - {@code TYPE_CREATE_ITEM}  创建商品或创建时错误; - {@code TYPE_UPDATE_ITEM} 更新商品或更新时错误; - {@code TYPE_CREATE_OR_UPDATE_ITEM} 创建和更新商品或过程中的错误; - {@code TYPE_STOCKS_CHANGED}  改变卖家仓库上的残留; - {@code TYPE_FBO_POSTING_NEW} 新发货 FBO; - {@code TYPE_FBO_POSTING_CANCELLED} 取消 FBO发货; - {@code TYPE_FBO_POSTING_STATE_CHANGED} 改变FBO发送状态; - {@code TYPE_FBO_POSTING_DELIVERY_DATE_CHANGED} 改变FBO发送日期; - {@code TYPE_FBO_STOCKS_CHANGED} 改变Ozon仓库剩余; - {@code TYPE_ORDER_NEW} 新订单; - {@code TYPE_ORDER_CANCELLED} 取消订单; - {@code TYPE_ORDER_STATE_CHANGED} 改变订单状态.
     */
    @JsonProperty("types")
    private List<Notificationv1UpdateNotificationRequestTypeEnum> types;

    /**
     * 现在,我们要把它带到一个新的URL.
     */
    @JsonProperty("url")
    private String url;
}
