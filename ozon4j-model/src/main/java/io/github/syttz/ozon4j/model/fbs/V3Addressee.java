package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 接收者的联系方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3Addressee {

    /**
     * 买家的姓名.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 接收者的替代电话.
     *
     * 格式： +7(XXX)XXX-XX-XX
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 接收者的额外电话号码,以语音方式输入. 只有送货服务的 realFBS 发送: - {@code 3pl_tracking} 外服务的送货,卖家注册订单. - {@code non_integrated} 卖家的力量的送货.
     */
    @JsonProperty("pin")
    private String pin;
}
