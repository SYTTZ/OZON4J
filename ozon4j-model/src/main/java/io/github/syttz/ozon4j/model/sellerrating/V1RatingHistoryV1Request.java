package io.github.syttz.ozon4j.model.sellerrating;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class V1RatingHistoryV1Request {

    /**
     * 时间开始.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_from")
    private OffsetDateTime dateFrom;

    /**
     * 时间结束.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_to")
    private OffsetDateTime dateTo;

    /**
     * 评级过器. 需要在该期间的评级中获得值: - {@code rating_on_time}  过去30天的订单的百分比. - {@code rating_review_avg_score_total}  平均对所有商品的评价. - {@code rating_ssl}  根据FBO的工作评价. 考虑了 {@code rating_on_time_supply_delivery}, {@code rating_on_time_supply_cancellation}和 {@code rating_order_accuracy}. - {@code rating_on_time_supply_delivery}  您在过去60天的时间间隔中带到仓库的百分比. ZX107XZZ 过去60天内没有过剩,缺陷,转变和结婚的交付率. - {@code rating_on_time_supply_cancellation} 过去60天内完成或迟迟取消的交付申请的百分比. - {@code rating_reaction_time} 消费者平均在过去30天内等待他们的第一次聊天留言的秒钟时间.  现在,我们要做什么? 如果您想了解{@code rating_on_time}和{@code rating_review_avg_score_total}评级的罚款分数,请在此参数中和{@code with_premium_scores=true}中输入所需的评级值.
     */
    @JsonProperty("ratings")
    private List<String> ratings;

    /**
     * 标志是,答案需要在Premium程序中返回罚款分数信息.
     */
    @JsonProperty("with_premium_scores")
    private Boolean withPremiumScores;
}
