package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1CarriageCourierContactSetRequest {

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 这就是卖家的电话.
     *
     * 格式： +86(XXX)XXXX-XXXX
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 微信是卖家的.
     *
     * 长度：至少 1 个字符。
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("wechat_nickname")
    private String wechatNickname;

    /**
     * 给快递员留言.
     *
     * 长度：最多 500 个字符。
     */
    @JsonProperty("comment")
    private String comment;
}
