package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 选器设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2PostingFBSActListFilter {

    /**
     * 发货的开始日期.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 货物的最后日期.
     */
    @JsonProperty("date_to")
    private String dateTo;

    /**
     * 交付服务的集成类型: - {@code ozon}  Ozon 力量的交付. - {@code aggregator}  外交服务, Ozon 登记订单. - {@code 3pl_tracking}  外交服务的交付,卖家登记订单. - {@code non_integrated}  卖家的力量的交付.
     */
    @JsonProperty("integration_type")
    private String integrationType;

    /**
     * 运输状态: - {@code new} 新, - {@code awaiting_retry} 重复创建尝试, - {@code in_process} 集, - {@code success} 创建, - {@code error} 创建错误, - {@code sended} 发送, - {@code received} 收到, - {@code formed} 集, - {@code cancelled} 取消, - {@code pending} 在组装队伍, - {@code completion_enqueued} 在完成队伍, - {@code completion_processing} 在完成过程中, - {@code completion_failed} 完成时的错误, - {@code cancelation_enqueued} 在取消的排队, - {@code cancelation_processing} 在取消过程中, - {@code cancelation_failed} 取消时的错误, - {@code completed} 完成, - {@code closed} 关闭.
     */
    @JsonProperty("status")
    private List<String> status;
}
