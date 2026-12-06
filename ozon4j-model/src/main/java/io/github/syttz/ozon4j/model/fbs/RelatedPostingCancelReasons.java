package io.github.syttz.ozon4j.model.fbs;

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
public class RelatedPostingCancelReasons {

    /**
     * 销售者拒绝了仲裁. 销售者拒绝了仲裁. 销售者拒绝了仲裁. 销售者拒绝了订单. 购买者没有收取订单. 销售服务:没有送货. 销售服务丢失了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单. 销售人员拒绝了订单.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 取消的原因.
     */
    @JsonProperty("title")
    private String title;

    /**
     * 发货取消的发起者: - {@code buyer} 买家, - {@code seller} 卖家.
     */
    @JsonProperty("type_id")
    private String typeId;
}
