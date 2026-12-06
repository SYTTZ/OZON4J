package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsCustomer {

    @JsonProperty("address")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsCustomerAddress address;

    /**
     * 买家的电子邮件.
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
     * 买家的另一个联系电话.
     */
    @JsonProperty("phone")
    private String phone;
}
