package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 报表的标题表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetRealizationReportResponseV2Header {

    /**
     * 签订的日期.
     */
    @JsonProperty("contract_date")
    private String contractDate;

    /**
     * 合同号码.
     */
    @JsonProperty("contract_number")
    private String contractNumber;

    /**
     * 货币.
     */
    @JsonProperty("currency_sys_name")
    private String currencySysName;

    /**
     * 文件的形成日期.
     */
    @JsonProperty("doc_date")
    private String docDate;

    /**
     * 执行报表号码.
     */
    @JsonProperty("number")
    private String number;

    /**
     * 收费者的值.
     */
    @JsonProperty("payer_inn")
    private String payerInn;

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("payer_kpp")
    private String payerKpp;

    /**
     * 付款人的名字.
     */
    @JsonProperty("payer_name")
    private String payerName;

    /**
     * 收件人的信息.
     */
    @JsonProperty("receiver_inn")
    private String receiverInn;

    /**
     * 收件人的票.
     */
    @JsonProperty("receiver_kpp")
    private String receiverKpp;

    /**
     * 收件人名.
     */
    @JsonProperty("receiver_name")
    private String receiverName;

    /**
     * 时间开始.
     */
    @JsonProperty("start_date")
    private String startDate;

    /**
     * 时间结束.
     */
    @JsonProperty("stop_date")
    private String stopDate;
}
