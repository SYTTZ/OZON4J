package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于声明的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetEtgbResponseResultEtgb {

    /**
     * 这是一个号码.
     */
    @JsonProperty("number")
    private String number;

    /**
     * 创建日期.
     */
    @JsonProperty("date")
    private String date;

    /**
     * 如果该字段空白,并且您需要文件,请联系Ozon支持.
     */
    @JsonProperty("url")
    private String url;
}
