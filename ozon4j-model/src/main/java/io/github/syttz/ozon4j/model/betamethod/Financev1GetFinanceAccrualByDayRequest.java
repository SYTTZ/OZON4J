package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayRequest {

    /**
     * 计算日期. 最早的时间是2022年1月1日. 如果输入{@code last_id},请输入之前的{@code date}值.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date")
    private String date;

    /**
     * 在页面上最后值的标识符. 在第一个查询时,请空放这个字段. 为了获得下列值,请从前一个查询的答案中输入{@code last_id}. 标识符寿命为15分钟.
     */
    @JsonProperty("last_id")
    private String lastId;
}
