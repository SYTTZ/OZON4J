package io.github.syttz.ozon4j.core.api;

import io.github.syttz.ozon4j.core.api.analyticsapi.AnalyticsAPIApi;
import io.github.syttz.ozon4j.core.api.apikey.APIkeyApi;
import io.github.syttz.ozon4j.core.api.barcodeapi.BarcodeAPIApi;
import io.github.syttz.ozon4j.core.api.betamethod.BetaMethodApi;
import io.github.syttz.ozon4j.core.api.brandapi.BrandAPIApi;
import io.github.syttz.ozon4j.core.api.cancellationapi.CancellationAPIApi;
import io.github.syttz.ozon4j.core.api.cancelreason.CancelReasonAPIApi;
import io.github.syttz.ozon4j.core.api.carriageapi.CarriageAPIApi;
import io.github.syttz.ozon4j.core.api.categoryapi.CategoryAPIApi;
import io.github.syttz.ozon4j.core.api.certificationapi.CertificationAPIApi;
import io.github.syttz.ozon4j.core.api.chatapi.ChatAPIApi;
import io.github.syttz.ozon4j.core.api.deliveryapi.DeliveryAPIApi;
import io.github.syttz.ozon4j.core.api.deliveryfbp.DeliveryFBPApi;
import io.github.syttz.ozon4j.core.api.deliveryfbpdraft.DeliveryFBPDraftApi;
import io.github.syttz.ozon4j.core.api.deliveryfbs.DeliveryFBSApi;
import io.github.syttz.ozon4j.core.api.deliveryrfbs.DeliveryrFBSApi;
import io.github.syttz.ozon4j.core.api.digital.DigitalApi;
import io.github.syttz.ozon4j.core.api.draftdirect.DraftDirectFBPApi;
import io.github.syttz.ozon4j.core.api.draftdrop.DraftDropOffFBPApi;
import io.github.syttz.ozon4j.core.api.draftpickup.DraftPickupFBPApi;
import io.github.syttz.ozon4j.core.api.fbo.FBOApi;
import io.github.syttz.ozon4j.core.api.fboposting.FBOPostingAPIApi;
import io.github.syttz.ozon4j.core.api.fbosupply.FBOSupplyRequestApi;
import io.github.syttz.ozon4j.core.api.fbotransport.FBOTransportApi;
import io.github.syttz.ozon4j.core.api.fbowarehouse.FBOWarehouseApi;
import io.github.syttz.ozon4j.core.api.fbs.FBSApi;
import io.github.syttz.ozon4j.core.api.fbsr.FBSRFBSMarksApi;
import io.github.syttz.ozon4j.core.api.fbswarehouse.FBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.api.financeapi.FinanceAPIApi;
import io.github.syttz.ozon4j.core.api.notification.NotificationApi;
import io.github.syttz.ozon4j.core.api.orderapi.OrderAPIApi;
import io.github.syttz.ozon4j.core.api.orderdirect.OrderDirectFBPApi;
import io.github.syttz.ozon4j.core.api.orderdrop.OrderDropOffFBPApi;
import io.github.syttz.ozon4j.core.api.orderpickup.OrderPickupFBPApi;
import io.github.syttz.ozon4j.core.api.pass.PassApi;
import io.github.syttz.ozon4j.core.api.polygonapi.PolygonAPIApi;
import io.github.syttz.ozon4j.core.api.premium.PremiumApi;
import io.github.syttz.ozon4j.core.api.pricesstocks.PricesStocksAPIApi;
import io.github.syttz.ozon4j.core.api.pricingstrategy.PricingStrategyAPIApi;
import io.github.syttz.ozon4j.core.api.productapi.ProductAPIApi;
import io.github.syttz.ozon4j.core.api.promos.PromosApi;
import io.github.syttz.ozon4j.core.api.promosbeta.PromosBetaApi;
import io.github.syttz.ozon4j.core.api.questionsanswers.QuestionsAnswersApi;
import io.github.syttz.ozon4j.core.api.receipt.ReceiptApi;
import io.github.syttz.ozon4j.core.api.reportapi.ReportAPIApi;
import io.github.syttz.ozon4j.core.api.returnapi.ReturnAPIApi;
import io.github.syttz.ozon4j.core.api.returnsapi.ReturnsAPIApi;
import io.github.syttz.ozon4j.core.api.reviewapi.ReviewAPIApi;
import io.github.syttz.ozon4j.core.api.reviewapibeta.ReviewAPIBetaApi;
import io.github.syttz.ozon4j.core.api.rfbs.RFBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.api.rfbsreturns.RFBSReturnsAPIApi;
import io.github.syttz.ozon4j.core.api.selleractions.SellerActionsApi;
import io.github.syttz.ozon4j.core.api.sellerinfo.SellerInfoApi;
import io.github.syttz.ozon4j.core.api.sellerrating.SellerRatingApi;
import io.github.syttz.ozon4j.core.api.supplierapi.SupplierAPIApi;
import io.github.syttz.ozon4j.core.api.supplyorder.SupplyOrderAPIApi;
import io.github.syttz.ozon4j.core.api.warehouseapi.WarehouseAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import java.io.IOException;

/**
 * Ozon Seller API 客户端门面
 *
 * 获取子 Service：57 个领域；通用兜底 post/get 支持文档中尚未封装的接口。
 */
public interface OzonClient extends AutoCloseable {

    /**
     * Seller API 子类型：包含全部 Seller 领域 Service（{@link SellerClient}）。
     *
     * <p>与直接调用 {@code client.sellerInfoApi()} 等价（这些方法仍保留在门面上）。</p>
     */
    SellerClient seller();

    /**
     * Performance API（营销/广告）子类型：6 个领域 Service（{@link PerformanceClient}）。
     *
     * <p>需要 {@code OzonClientConfig} 中配置了 Performance 凭据（clientId / clientSecret），
     * 否则调用时会抛出明确错误。</p>
     */
    PerformanceClient performance();

    /** APIkey */
    APIkeyApi apIkeyApi();

    /** SellerInfo */
    SellerInfoApi sellerInfoApi();

    /** CategoryAPI */
    CategoryAPIApi categoryAPIApi();

    /** ProductAPI */
    ProductAPIApi productAPIApi();

    /** BarcodeAPI */
    BarcodeAPIApi barcodeAPIApi();

    /** Prices&StocksAPI */
    PricesStocksAPIApi pricesStocksAPIApi();

    /** Promos */
    PromosApi promosApi();

    /** PricingStrategyAPI */
    PricingStrategyAPIApi pricingStrategyAPIApi();

    /** Pass */
    PassApi passApi();

    /** BrandAPI */
    BrandAPIApi brandAPIApi();

    /** CertificationAPI */
    CertificationAPIApi certificationAPIApi();

    /** WarehouseAPI */
    WarehouseAPIApi warehouseAPIApi();

    /** FBOWarehouse */
    FBOWarehouseApi fboWarehouseApi();

    /** PolygonAPI */
    PolygonAPIApi polygonAPIApi();

    /** FBO */
    FBOApi fboApi();

    /** FboSupplyRequest */
    FBOSupplyRequestApi fboSupplyRequestApi();

    /** FBOTransport */
    FBOTransportApi fboTransportApi();

    /** FBS&rFBSMarks */
    FBSRFBSMarksApi fbsrfbsMarksApi();

    /** DeliveryFBS */
    DeliveryFBSApi deliveryFBSApi();

    /** DeliveryrFBS */
    DeliveryrFBSApi deliveryrFBSApi();

    /** FBS */
    FBSApi fbsApi();

    /** RFBSReturnsAPI */
    RFBSReturnsAPIApi rfbsReturnsAPIApi();

    /** CancellationAPI */
    CancellationAPIApi cancellationAPIApi();

    /** ReturnsAPI */
    ReturnsAPIApi returnsAPIApi();

    /** ReturnAPI */
    ReturnAPIApi returnAPIApi();

    /** ChatAPI */
    ChatAPIApi chatAPIApi();

    /** SupplierAPI */
    SupplierAPIApi supplierAPIApi();

    /** ReportAPI */
    ReportAPIApi reportAPIApi();

    /** AnalyticsAPI */
    AnalyticsAPIApi analyticsAPIApi();

    /** FinanceAPI */
    FinanceAPIApi financeAPIApi();

    /** Receipt */
    ReceiptApi receiptApi();

    /** SellerRating */
    SellerRatingApi sellerRatingApi();

    /** Digital */
    DigitalApi digitalApi();

    /** ReviewAPI */
    ReviewAPIApi reviewAPIApi();

    /** Questions&Answers */
    QuestionsAnswersApi questionsAnswersApi();

    /** BetaMethod */
    BetaMethodApi betaMethodApi();

    /** SupplyOrderAPI */
    SupplyOrderAPIApi supplyOrderAPIApi();

    /** FBSWarehouseSetup */
    FBSWarehouseSetupApi fbsWarehouseSetupApi();

    /** rFBSWarehouseSetup */
    RFBSWarehouseSetupApi rfbsWarehouseSetupApi();

    /** SellerActions */
    SellerActionsApi sellerActionsApi();

    /** PromosBeta */
    PromosBetaApi promosBetaApi();

    /** ReviewAPIBeta */
    ReviewAPIBetaApi reviewAPIBetaApi();

    /** DraftDirectFBP */
    DraftDirectFBPApi draftDirectFBPApi();

    /** DraftDropOffFBP */
    DraftDropOffFBPApi draftDropOffFBPApi();

    /** OrderDirectFBP */
    OrderDirectFBPApi orderDirectFBPApi();

    /** DeliveryFBP */
    DeliveryFBPApi deliveryFBPApi();

    /** DraftPickupFBP */
    DraftPickupFBPApi draftPickupFBPApi();

    /** DeliveryFBPDraft */
    DeliveryFBPDraftApi deliveryFBPDraftApi();

    /** OrderDropOffFBP */
    OrderDropOffFBPApi orderDropOffFBPApi();

    /** OrderPickupFBP */
    OrderPickupFBPApi orderPickupFBPApi();

    /** CarriageAPI */
    CarriageAPIApi carriageAPIApi();

    /** Premium */
    PremiumApi premiumApi();

    /** CancelReasonAPI */
    CancelReasonAPIApi cancelReasonAPIApi();

    /** DeliveryAPI */
    DeliveryAPIApi deliveryAPIApi();

    /** OrderAPI */
    OrderAPIApi orderAPIApi();

    /** FboPostingAPI */
    FBOPostingAPIApi fboPostingAPIApi();

    /** Notification */
    NotificationApi notificationApi();

    // ------------------------------------------------------------------ 通用兜底

    /**
     * 通用 POST：请求体任意对象（POJO / Map / JSON 字符串），以 responseType 解析成功响应。
     * 用于 Ozon 新增但本 SDK 尚未生成方法的接口。
     */
    <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException;

    /** 通用 POST：只关心成功/失败（文档中成功响应未声明结构时）。 */
    OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException;

    /** 通用 POST：返回原始响应文本，自行解析。 */
    String postRaw(String path, Object body) throws OzonErrorException;

    // ------------------------------------------------------------------ 运行时配置

    /** 设置重试次数，对后续调用生效。 */
    void setMaxRetryTimes(int maxRetryTimes);

    /** 设置指数退避基准毫秒。 */
    void setRetrySleepMillis(long retrySleepMillis);

    /** 当前使用的 HTTP 实现。 */
    io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind();

    /** 关闭底层连接池。 */
    @Override
    void close();
}
