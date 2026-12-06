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
public class V3AddresseeFbsLists {

    /**
     * 买家的姓名.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 接收者的电话. 总是返回空行 {@code ""}. 为了获得更换电话号码,使用 [/v3/posting/fbs/get](#operation/PostingAPI_GetFbsPostingV3).
     */
    @JsonProperty("phone")
    private String phone;
}
