package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalyticsAnalyticsGetDataRequest {

    /**
     * 如果您没有Premium订阅,请输入过去三个月的日期.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 报表的数据日期.
     */
    @JsonProperty("date_to")
    private String dateTo;

    /**
     * 团队数据. 团队方式,所有卖家可用: - {@code unknownDimension} 未知尺寸; - {@code sku} 商品标识符; - {@code spu} 商品标识符 联合卡; - {@code day} 日; - {@code week} 周; - {@code month} 月. 团队方式,只有注册的卖家可用 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus): - {@code year} 年; - {@code category1} 第一级别的类型; - {@code category2} 第二级别的类型; - {@code brand} 品牌; - {@code modelID} 模型; - {@code descriptionType} 商品类型.
     */
    @JsonProperty("dimension")
    private List<SellerserviceanalyticsDimension> dimension;

    /**
     * 光器.
     */
    @JsonProperty("filters")
    private List<AnalyticsFilter> filters;

    /**
     * 答案中的值数: - 最多1000, - 最少1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果有更多的,你会得到一个错误的{@code InvalidArgument}. 列表的米,第二个将形成一个报表. 列表可供所有卖家使用: - {@code revenue} 订单, - {@code ordered_units} 订单商品. 列表仅供注册的卖家使用 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus): - {@code unknown_metric} 未知. - {@code hits_view_search} 查找和类目显示. - {@code hits_view_pdp} 商品卡上的显示. - {@code hits_view} 所有显示. - {@code hits_tocart_search} 搜索或类目的篮子里. - {@code hits_tocart_pdp} 商品卡的篮子里. - {@code hits_tocart} 全部添加到篮子里. - {@code session_view_search} 搜索或目录中的显示. 查看商品卡的唯一访问者. - {@code session_view} 所有会议. 唯一访问者. - {@code conv_tocart_search} 转换到搜索或类目的篮子. - {@code conv_tocart_pdp} 转换到商品卡的篮子. - {@code conv_tocart} 总转换到篮子. - {@code returns} 返回货物. - {@code cancellations} 取消货物. - {@code delivered_units} 送货物. - {@code position_category} 搜索中的位置和类目.
     */
    @JsonProperty("metrics")
    private List<AnalyticsMetric> metrics;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * 报表的排序设置.
     */
    @JsonProperty("sort")
    private List<AnalyticsSorting> sort;
}
