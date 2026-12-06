package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 报表类型: - {@code ALL} 所有报表; - {@code SELLER_PRODUCTS}  商品报表; - {@code SELLER_STOCK}  商品余额报表; - {@code SELLER_RETURNS}  返回报表; - {@code SELLER_POSTINGS}  发货报表; - {@code SELLER_DISCOUNTED}  价值观的商品报表; - {@code MUTUAL_SETTLEMENT}  相互账单报表; - {@code DOCUMENT_B2B_SALES}  卖给法人的报表; - {@code COMPENSATION_REPORT}  补偿报表; - {@code DECOMPENSATION_REPORT}  补偿报表; - {@code MARKED_PRODUCTS_SALES} 标记的商品销售报表; - {@code SELLER_PLACEMENT_BY_PRODUCTS} 关于商品的销售价值的报表; - {@code SELLER_PLACEMENT_BY_SUPPLIES} 关于供应的销售价值的报表; - {@code FINANCE_REALIZATION_NUMBER} 关于商品的销售报表; - {@code FINANCE_REALIZATION_NUMBER_POSTING} 关于商品的销售后的报表.
 *
 * 该对象在文档中没有任何字段，生成空 POJO 以便接收/发送 {}。
 */
@Data
@Builder
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportListRequestReportType {

    // 文档中该对象没有声明任何字段（空对象）
}
