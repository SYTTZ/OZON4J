package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要添加答案的额外字段.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv3FbsPostingWithParamsExamplars {

    /**
     * 现在,我们需要分析数据.
     */
    @JsonProperty("analytics_data")
    private Boolean analyticsData;

    /**
     * 添加发送字符号.
     */
    @JsonProperty("barcodes")
    private Boolean barcodes;

    /**
     * 加入财务数据.
     */
    @JsonProperty("financial_data")
    private Boolean financialData;

    /**
     * 答案需要法律信息.
     */
    @JsonProperty("legal_info")
    private Boolean legalInfo;

    /**
     * 答案是添加有关产品的数据和产品副本.
     */
    @JsonProperty("product_exemplars")
    private Boolean productExemplars;

    /**
     * 连接发送的发送号码是组装时分开的发送号码.
     */
    @JsonProperty("related_postings")
    private Boolean relatedPostings;

    /**
     * 执行返回值的转化.
     */
    @JsonProperty("translit")
    private Boolean translit;
}
