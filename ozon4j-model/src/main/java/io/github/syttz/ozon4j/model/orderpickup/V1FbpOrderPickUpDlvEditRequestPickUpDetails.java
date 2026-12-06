package io.github.syttz.ozon4j.model.orderpickup;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 发送者的详细信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpOrderPickUpDlvEditRequestPickUpDetails {

    /**
     * 发送者的身份.
     */
    @JsonProperty("sender_name")
    private String senderName;

    /**
     * 发送者的电话号码.
     */
    @JsonProperty("sender_phone")
    private String senderPhone;
}
