package io.github.syttz.ozon4j.generator.doc;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 服务（tag）的中文名人工校对表。
 *
 * <p>swagger 里的 {@code x-displayName} 是俄文经机器翻译得到的，部分结果不可用
 * （例如 {@code Promos -> "臭氧股份"}、{@code SellerActions -> "卖家的股票"}）。
 * 这 57 个 tag 是固定集合，人工校对一次即可长期复用。</p>
 *
 * <p>命中本表的优先使用本表；未命中的仍用 {@code x-displayName}。</p>
 */
final class ServiceDisplayNames {

    private static final Map<String, String> NAMES = new LinkedHashMap<>();

    static {
        // 基础与账户
        put("APIkey", "API 密钥");
        put("SellerInfo", "卖家信息");
        put("SellerRating", "卖家评级");
        put("Premium", "Premium 高级方法");
        put("Notification", "通知");

        // 商品
        put("ProductAPI", "商品上传与更新");
        put("CategoryAPI", "类目属性与特征");
        put("BarcodeAPI", "商品条码");
        put("BrandAPI", "品牌证书");
        put("CertificationAPI", "商品质量证书");
        put("Prices&StocksAPI", "商品价格与库存");
        put("PricingStrategyAPI", "价格策略");
        put("Digital", "数字商品");

        // 促销
        put("Promos", "促销活动");
        put("PromosBeta", "促销活动（Beta）");
        put("SellerActions", "卖家活动");

        // 订单与发货单
        put("FBS", "FBS / rFBS 订单处理");
        put("FboPostingAPI", "FBO 发货单");
        put("OrderAPI", "订单");
        put("CancellationAPI", "取消订单");
        put("CancelReasonAPI", "取消原因");
        put("Pass", "通行证（自提预约）");

        // FBO
        put("FBO", "FBO 供货单");
        put("FboSupplyRequest", "FBO 供货申请");
        put("SupplyOrderAPI", "FBO 供货单与单据");
        put("FBOTransport", "FBO 运输货位");
        put("FBOWarehouse", "FBO 仓库");

        // FBS / rFBS
        put("DeliveryFBS", "FBS 发货单");
        put("DeliveryrFBS", "rFBS 发货单");
        put("FBSWarehouseSetup", "FBS 仓库设置");
        put("rFBSWarehouseSetup", "rFBS Express 仓库设置");
        put("FBS&rFBSMarks", "FBS/rFBS 标记码");

        // FBP（跨境）
        put("DeliveryFBP", "FBP 供货");
        put("DeliveryFBPDraft", "FBP 供货草稿");
        put("DraftDirectFBP", "FBP 直发草稿");
        put("DraftDropOffFBP", "FBP Drop-off 草稿");
        put("DraftPickupFBP", "FBP Pick-up 草稿");
        put("OrderDirectFBP", "FBP 直发订单");
        put("OrderDropOffFBP", "FBP Drop-off 订单");
        put("OrderPickupFBP", "FBP Pick-up 订单");

        // 配送与物流
        put("DeliveryAPI", "配送方法");
        put("CarriageAPI", "货运（Carriage）");
        put("WarehouseAPI", "FBS / rFBS 仓库");
        put("PolygonAPI", "配送范围（多边形）");
        put("SupplierAPI", "供应商");

        // 退货
        put("ReturnAPI", "退货运输");
        put("ReturnsAPI", "FBO / FBS 退货");
        put("RFBSReturnsAPI", "rFBS 退货");

        // 评论与沟通
        put("ReviewAPI", "商品评价");
        put("ReviewAPIBeta", "商品评价（Beta）");
        put("Questions&Answers", "商品问答");
        put("ChatAPI", "买家聊天");

        // 财务与报表
        put("FinanceAPI", "财务");
        put("ReportAPI", "报表");
        put("AnalyticsAPI", "分析报表");
        put("Receipt", "收据");

        // 其他
        put("BetaMethod", "其他方法");
    }

    private static void put(String tag, String name) {
        NAMES.put(tag, name);
    }

    private ServiceDisplayNames() {
    }

    /** 人工校对的中文名；没有则返回 null。 */
    static String get(String tag) {
        return NAMES.get(tag);
    }

    static int size() {
        return NAMES.size();
    }

    /** 全部已校对的 tag（供测试校验覆盖率）。 */
    static java.util.Set<String> tags() {
        return java.util.Collections.unmodifiableSet(NAMES.keySet());
    }
}
