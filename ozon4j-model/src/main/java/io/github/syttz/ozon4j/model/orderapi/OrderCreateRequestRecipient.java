package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收件人信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreateRequestRecipient {

    /**
     * 他们的名字.
     */
    @JsonProperty("recipient_first_name")
    private String recipientFirstName;

    /**
     * 姓名.
     */
    @JsonProperty("recipient_last_name")
    private String recipientLastName;

    /**
     * 我知道你的父亲的名字.
     */
    @JsonProperty("recipient_middle_name")
    private String recipientMiddleName;

    /**
     * 电话号码.
     */
    @JsonProperty("recipient_phone")
    private String recipientPhone;
}
