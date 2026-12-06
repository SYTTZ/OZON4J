package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 买家的数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3CustomerFbsLists {

    @JsonProperty("address")
    private V3Address address;

    /**
     * 买家的电子邮件地址.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * 买家的标识符.
     */
    @JsonProperty("customer_id")
    private Long customerId;

    /**
     * 买家的姓名.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 买家的电话. 总是返回空行 {@code ""}. 为了获得更换电话号码,使用 [/v3/posting/fbs/get](#operation/PostingAPI_GetFbsPostingV3).
     */
    @JsonProperty("phone")
    private String phone;
}
