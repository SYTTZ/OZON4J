package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 买家的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreateRequestBuyer {

    /**
     * 电子邮件.
     */
    @JsonProperty("email")
    private String email;

    /**
     * 他们的名字.
     */
    @JsonProperty("first_name")
    private String firstName;

    /**
     * 姓名.
     */
    @JsonProperty("last_name")
    private String lastName;

    /**
     * 我知道你的父亲的名字.
     */
    @JsonProperty("middle_name")
    private String middleName;

    /**
     * 电话号码.
     */
    @JsonProperty("phone")
    private String phone;
}
