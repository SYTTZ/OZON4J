package com.syt.ozon4j.core.api.impl;

import com.syt.ozon4j.core.api.OzonClient;
import com.syt.ozon4j.core.api.analyticsapi.AnalyticsAPIApi;
import com.syt.ozon4j.core.api.analyticsapi.impl.AnalyticsAPIApiImpl;
import com.syt.ozon4j.core.api.apikey.APIkeyApi;
import com.syt.ozon4j.core.api.apikey.impl.APIkeyApiImpl;
import com.syt.ozon4j.core.api.barcodeapi.BarcodeAPIApi;
import com.syt.ozon4j.core.api.barcodeapi.impl.BarcodeAPIApiImpl;
import com.syt.ozon4j.core.api.betamethod.BetaMethodApi;
import com.syt.ozon4j.core.api.betamethod.impl.BetaMethodApiImpl;
import com.syt.ozon4j.core.api.brandapi.BrandAPIApi;
import com.syt.ozon4j.core.api.brandapi.impl.BrandAPIApiImpl;
import com.syt.ozon4j.core.api.cancellationapi.CancellationAPIApi;
import com.syt.ozon4j.core.api.cancellationapi.impl.CancellationAPIApiImpl;
import com.syt.ozon4j.core.api.cancelreason.CancelReasonAPIApi;
import com.syt.ozon4j.core.api.cancelreason.impl.CancelReasonAPIApiImpl;
import com.syt.ozon4j.core.api.carriageapi.CarriageAPIApi;
import com.syt.ozon4j.core.api.carriageapi.impl.CarriageAPIApiImpl;
import com.syt.ozon4j.core.api.categoryapi.CategoryAPIApi;
import com.syt.ozon4j.core.api.categoryapi.impl.CategoryAPIApiImpl;
import com.syt.ozon4j.core.api.certificationapi.CertificationAPIApi;
import com.syt.ozon4j.core.api.certificationapi.impl.CertificationAPIApiImpl;
import com.syt.ozon4j.core.api.chatapi.ChatAPIApi;
import com.syt.ozon4j.core.api.chatapi.impl.ChatAPIApiImpl;
import com.syt.ozon4j.core.api.deliveryapi.DeliveryAPIApi;
import com.syt.ozon4j.core.api.deliveryapi.impl.DeliveryAPIApiImpl;
import com.syt.ozon4j.core.api.deliveryfbp.DeliveryFBPApi;
import com.syt.ozon4j.core.api.deliveryfbp.impl.DeliveryFBPApiImpl;
import com.syt.ozon4j.core.api.deliveryfbpdraft.DeliveryFBPDraftApi;
import com.syt.ozon4j.core.api.deliveryfbpdraft.impl.DeliveryFBPDraftApiImpl;
import com.syt.ozon4j.core.api.deliveryfbs.DeliveryFBSApi;
import com.syt.ozon4j.core.api.deliveryfbs.impl.DeliveryFBSApiImpl;
import com.syt.ozon4j.core.api.deliveryrfbs.DeliveryrFBSApi;
import com.syt.ozon4j.core.api.deliveryrfbs.impl.DeliveryrFBSApiImpl;
import com.syt.ozon4j.core.api.digital.DigitalApi;
import com.syt.ozon4j.core.api.digital.impl.DigitalApiImpl;
import com.syt.ozon4j.core.api.draftdirect.DraftDirectFBPApi;
import com.syt.ozon4j.core.api.draftdirect.impl.DraftDirectFBPApiImpl;
import com.syt.ozon4j.core.api.draftdrop.DraftDropOffFBPApi;
import com.syt.ozon4j.core.api.draftdrop.impl.DraftDropOffFBPApiImpl;
import com.syt.ozon4j.core.api.draftpickup.DraftPickupFBPApi;
import com.syt.ozon4j.core.api.draftpickup.impl.DraftPickupFBPApiImpl;
import com.syt.ozon4j.core.api.fbo.FBOApi;
import com.syt.ozon4j.core.api.fbo.impl.FBOApiImpl;
import com.syt.ozon4j.core.api.fboposting.FBOPostingAPIApi;
import com.syt.ozon4j.core.api.fboposting.impl.FBOPostingAPIApiImpl;
import com.syt.ozon4j.core.api.fbosupply.FBOSupplyRequestApi;
import com.syt.ozon4j.core.api.fbosupply.impl.FBOSupplyRequestApiImpl;
import com.syt.ozon4j.core.api.fbotransport.FBOTransportApi;
import com.syt.ozon4j.core.api.fbotransport.impl.FBOTransportApiImpl;
import com.syt.ozon4j.core.api.fbowarehouse.FBOWarehouseApi;
import com.syt.ozon4j.core.api.fbowarehouse.impl.FBOWarehouseApiImpl;
import com.syt.ozon4j.core.api.fbs.FBSApi;
import com.syt.ozon4j.core.api.fbs.impl.FBSApiImpl;
import com.syt.ozon4j.core.api.fbsr.FBSRFBSMarksApi;
import com.syt.ozon4j.core.api.fbsr.impl.FBSRFBSMarksApiImpl;
import com.syt.ozon4j.core.api.fbswarehouse.FBSWarehouseSetupApi;
import com.syt.ozon4j.core.api.fbswarehouse.impl.FBSWarehouseSetupApiImpl;
import com.syt.ozon4j.core.api.financeapi.FinanceAPIApi;
import com.syt.ozon4j.core.api.financeapi.impl.FinanceAPIApiImpl;
import com.syt.ozon4j.core.api.notification.NotificationApi;
import com.syt.ozon4j.core.api.notification.impl.NotificationApiImpl;
import com.syt.ozon4j.core.api.orderapi.OrderAPIApi;
import com.syt.ozon4j.core.api.orderapi.impl.OrderAPIApiImpl;
import com.syt.ozon4j.core.api.orderdirect.OrderDirectFBPApi;
import com.syt.ozon4j.core.api.orderdirect.impl.OrderDirectFBPApiImpl;
import com.syt.ozon4j.core.api.orderdrop.OrderDropOffFBPApi;
import com.syt.ozon4j.core.api.orderdrop.impl.OrderDropOffFBPApiImpl;
import com.syt.ozon4j.core.api.orderpickup.OrderPickupFBPApi;
import com.syt.ozon4j.core.api.orderpickup.impl.OrderPickupFBPApiImpl;
import com.syt.ozon4j.core.api.pass.PassApi;
import com.syt.ozon4j.core.api.pass.impl.PassApiImpl;
import com.syt.ozon4j.core.api.polygonapi.PolygonAPIApi;
import com.syt.ozon4j.core.api.polygonapi.impl.PolygonAPIApiImpl;
import com.syt.ozon4j.core.api.premium.PremiumApi;
import com.syt.ozon4j.core.api.premium.impl.PremiumApiImpl;
import com.syt.ozon4j.core.api.pricesstocks.PricesStocksAPIApi;
import com.syt.ozon4j.core.api.pricesstocks.impl.PricesStocksAPIApiImpl;
import com.syt.ozon4j.core.api.pricingstrategy.PricingStrategyAPIApi;
import com.syt.ozon4j.core.api.pricingstrategy.impl.PricingStrategyAPIApiImpl;
import com.syt.ozon4j.core.api.productapi.ProductAPIApi;
import com.syt.ozon4j.core.api.productapi.impl.ProductAPIApiImpl;
import com.syt.ozon4j.core.api.promos.PromosApi;
import com.syt.ozon4j.core.api.promos.impl.PromosApiImpl;
import com.syt.ozon4j.core.api.promosbeta.PromosBetaApi;
import com.syt.ozon4j.core.api.promosbeta.impl.PromosBetaApiImpl;
import com.syt.ozon4j.core.api.questionsanswers.QuestionsAnswersApi;
import com.syt.ozon4j.core.api.questionsanswers.impl.QuestionsAnswersApiImpl;
import com.syt.ozon4j.core.api.receipt.ReceiptApi;
import com.syt.ozon4j.core.api.receipt.impl.ReceiptApiImpl;
import com.syt.ozon4j.core.api.reportapi.ReportAPIApi;
import com.syt.ozon4j.core.api.reportapi.impl.ReportAPIApiImpl;
import com.syt.ozon4j.core.api.returnapi.ReturnAPIApi;
import com.syt.ozon4j.core.api.returnapi.impl.ReturnAPIApiImpl;
import com.syt.ozon4j.core.api.returnsapi.ReturnsAPIApi;
import com.syt.ozon4j.core.api.returnsapi.impl.ReturnsAPIApiImpl;
import com.syt.ozon4j.core.api.reviewapi.ReviewAPIApi;
import com.syt.ozon4j.core.api.reviewapi.impl.ReviewAPIApiImpl;
import com.syt.ozon4j.core.api.reviewapibeta.ReviewAPIBetaApi;
import com.syt.ozon4j.core.api.reviewapibeta.impl.ReviewAPIBetaApiImpl;
import com.syt.ozon4j.core.api.rfbs.RFBSWarehouseSetupApi;
import com.syt.ozon4j.core.api.rfbs.impl.RFBSWarehouseSetupApiImpl;
import com.syt.ozon4j.core.api.rfbsreturns.RFBSReturnsAPIApi;
import com.syt.ozon4j.core.api.rfbsreturns.impl.RFBSReturnsAPIApiImpl;
import com.syt.ozon4j.core.api.selleractions.SellerActionsApi;
import com.syt.ozon4j.core.api.selleractions.impl.SellerActionsApiImpl;
import com.syt.ozon4j.core.api.sellerinfo.SellerInfoApi;
import com.syt.ozon4j.core.api.sellerinfo.impl.SellerInfoApiImpl;
import com.syt.ozon4j.core.api.sellerrating.SellerRatingApi;
import com.syt.ozon4j.core.api.sellerrating.impl.SellerRatingApiImpl;
import com.syt.ozon4j.core.api.supplierapi.SupplierAPIApi;
import com.syt.ozon4j.core.api.supplierapi.impl.SupplierAPIApiImpl;
import com.syt.ozon4j.core.api.supplyorder.SupplyOrderAPIApi;
import com.syt.ozon4j.core.api.supplyorder.impl.SupplyOrderAPIApiImpl;
import com.syt.ozon4j.core.api.warehouseapi.WarehouseAPIApi;
import com.syt.ozon4j.core.api.warehouseapi.impl.WarehouseAPIApiImpl;
import com.syt.ozon4j.core.config.OzonClientConfig;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import java.io.IOException;

/**
 * OzonClient 的默认实现：OkHttp 异步 + Result 返回，失败不抛异常。
 */
public class OzonClientImpl implements OzonClient {

    private final OzonHttpClient executor;
    private final APIkeyApi apIkeyApi;
    private final SellerInfoApi sellerInfoApi;
    private final CategoryAPIApi categoryAPIApi;
    private final ProductAPIApi productAPIApi;
    private final BarcodeAPIApi barcodeAPIApi;
    private final PricesStocksAPIApi pricesStocksAPIApi;
    private final PromosApi promosApi;
    private final PricingStrategyAPIApi pricingStrategyAPIApi;
    private final PassApi passApi;
    private final BrandAPIApi brandAPIApi;
    private final CertificationAPIApi certificationAPIApi;
    private final WarehouseAPIApi warehouseAPIApi;
    private final FBOWarehouseApi fboWarehouseApi;
    private final PolygonAPIApi polygonAPIApi;
    private final FBOApi fboApi;
    private final FBOSupplyRequestApi fboSupplyRequestApi;
    private final FBOTransportApi fboTransportApi;
    private final FBSRFBSMarksApi fbsrfbsMarksApi;
    private final DeliveryFBSApi deliveryFBSApi;
    private final DeliveryrFBSApi deliveryrFBSApi;
    private final FBSApi fbsApi;
    private final RFBSReturnsAPIApi rfbsReturnsAPIApi;
    private final CancellationAPIApi cancellationAPIApi;
    private final ReturnsAPIApi returnsAPIApi;
    private final ReturnAPIApi returnAPIApi;
    private final ChatAPIApi chatAPIApi;
    private final SupplierAPIApi supplierAPIApi;
    private final ReportAPIApi reportAPIApi;
    private final AnalyticsAPIApi analyticsAPIApi;
    private final FinanceAPIApi financeAPIApi;
    private final ReceiptApi receiptApi;
    private final SellerRatingApi sellerRatingApi;
    private final DigitalApi digitalApi;
    private final ReviewAPIApi reviewAPIApi;
    private final QuestionsAnswersApi questionsAnswersApi;
    private final BetaMethodApi betaMethodApi;
    private final SupplyOrderAPIApi supplyOrderAPIApi;
    private final FBSWarehouseSetupApi fbsWarehouseSetupApi;
    private final RFBSWarehouseSetupApi rfbsWarehouseSetupApi;
    private final SellerActionsApi sellerActionsApi;
    private final PromosBetaApi promosBetaApi;
    private final ReviewAPIBetaApi reviewAPIBetaApi;
    private final DraftDirectFBPApi draftDirectFBPApi;
    private final DraftDropOffFBPApi draftDropOffFBPApi;
    private final OrderDirectFBPApi orderDirectFBPApi;
    private final DeliveryFBPApi deliveryFBPApi;
    private final DraftPickupFBPApi draftPickupFBPApi;
    private final DeliveryFBPDraftApi deliveryFBPDraftApi;
    private final OrderDropOffFBPApi orderDropOffFBPApi;
    private final OrderPickupFBPApi orderPickupFBPApi;
    private final CarriageAPIApi carriageAPIApi;
    private final PremiumApi premiumApi;
    private final CancelReasonAPIApi cancelReasonAPIApi;
    private final DeliveryAPIApi deliveryAPIApi;
    private final OrderAPIApi orderAPIApi;
    private final FBOPostingAPIApi fboPostingAPIApi;
    private final NotificationApi notificationApi;

    public OzonClientImpl(OzonClientConfig config) {
        this(OzonHttpClients.create(config));
    }

    /** 直接传入自定义实现（自定义代理/连接池/SSLContext 时使用）。 */
    public OzonClientImpl(com.syt.ozon4j.core.http.OzonHttpClient executor) {
        this.executor = executor;
        this.apIkeyApi = new APIkeyApiImpl(executor);
        this.sellerInfoApi = new SellerInfoApiImpl(executor);
        this.categoryAPIApi = new CategoryAPIApiImpl(executor);
        this.productAPIApi = new ProductAPIApiImpl(executor);
        this.barcodeAPIApi = new BarcodeAPIApiImpl(executor);
        this.pricesStocksAPIApi = new PricesStocksAPIApiImpl(executor);
        this.promosApi = new PromosApiImpl(executor);
        this.pricingStrategyAPIApi = new PricingStrategyAPIApiImpl(executor);
        this.passApi = new PassApiImpl(executor);
        this.brandAPIApi = new BrandAPIApiImpl(executor);
        this.certificationAPIApi = new CertificationAPIApiImpl(executor);
        this.warehouseAPIApi = new WarehouseAPIApiImpl(executor);
        this.fboWarehouseApi = new FBOWarehouseApiImpl(executor);
        this.polygonAPIApi = new PolygonAPIApiImpl(executor);
        this.fboApi = new FBOApiImpl(executor);
        this.fboSupplyRequestApi = new FBOSupplyRequestApiImpl(executor);
        this.fboTransportApi = new FBOTransportApiImpl(executor);
        this.fbsrfbsMarksApi = new FBSRFBSMarksApiImpl(executor);
        this.deliveryFBSApi = new DeliveryFBSApiImpl(executor);
        this.deliveryrFBSApi = new DeliveryrFBSApiImpl(executor);
        this.fbsApi = new FBSApiImpl(executor);
        this.rfbsReturnsAPIApi = new RFBSReturnsAPIApiImpl(executor);
        this.cancellationAPIApi = new CancellationAPIApiImpl(executor);
        this.returnsAPIApi = new ReturnsAPIApiImpl(executor);
        this.returnAPIApi = new ReturnAPIApiImpl(executor);
        this.chatAPIApi = new ChatAPIApiImpl(executor);
        this.supplierAPIApi = new SupplierAPIApiImpl(executor);
        this.reportAPIApi = new ReportAPIApiImpl(executor);
        this.analyticsAPIApi = new AnalyticsAPIApiImpl(executor);
        this.financeAPIApi = new FinanceAPIApiImpl(executor);
        this.receiptApi = new ReceiptApiImpl(executor);
        this.sellerRatingApi = new SellerRatingApiImpl(executor);
        this.digitalApi = new DigitalApiImpl(executor);
        this.reviewAPIApi = new ReviewAPIApiImpl(executor);
        this.questionsAnswersApi = new QuestionsAnswersApiImpl(executor);
        this.betaMethodApi = new BetaMethodApiImpl(executor);
        this.supplyOrderAPIApi = new SupplyOrderAPIApiImpl(executor);
        this.fbsWarehouseSetupApi = new FBSWarehouseSetupApiImpl(executor);
        this.rfbsWarehouseSetupApi = new RFBSWarehouseSetupApiImpl(executor);
        this.sellerActionsApi = new SellerActionsApiImpl(executor);
        this.promosBetaApi = new PromosBetaApiImpl(executor);
        this.reviewAPIBetaApi = new ReviewAPIBetaApiImpl(executor);
        this.draftDirectFBPApi = new DraftDirectFBPApiImpl(executor);
        this.draftDropOffFBPApi = new DraftDropOffFBPApiImpl(executor);
        this.orderDirectFBPApi = new OrderDirectFBPApiImpl(executor);
        this.deliveryFBPApi = new DeliveryFBPApiImpl(executor);
        this.draftPickupFBPApi = new DraftPickupFBPApiImpl(executor);
        this.deliveryFBPDraftApi = new DeliveryFBPDraftApiImpl(executor);
        this.orderDropOffFBPApi = new OrderDropOffFBPApiImpl(executor);
        this.orderPickupFBPApi = new OrderPickupFBPApiImpl(executor);
        this.carriageAPIApi = new CarriageAPIApiImpl(executor);
        this.premiumApi = new PremiumApiImpl(executor);
        this.cancelReasonAPIApi = new CancelReasonAPIApiImpl(executor);
        this.deliveryAPIApi = new DeliveryAPIApiImpl(executor);
        this.orderAPIApi = new OrderAPIApiImpl(executor);
        this.fboPostingAPIApi = new FBOPostingAPIApiImpl(executor);
        this.notificationApi = new NotificationApiImpl(executor);
    }

    @Override
    public APIkeyApi apIkeyApi() {
        return apIkeyApi;
    }

    @Override
    public SellerInfoApi sellerInfoApi() {
        return sellerInfoApi;
    }

    @Override
    public CategoryAPIApi categoryAPIApi() {
        return categoryAPIApi;
    }

    @Override
    public ProductAPIApi productAPIApi() {
        return productAPIApi;
    }

    @Override
    public BarcodeAPIApi barcodeAPIApi() {
        return barcodeAPIApi;
    }

    @Override
    public PricesStocksAPIApi pricesStocksAPIApi() {
        return pricesStocksAPIApi;
    }

    @Override
    public PromosApi promosApi() {
        return promosApi;
    }

    @Override
    public PricingStrategyAPIApi pricingStrategyAPIApi() {
        return pricingStrategyAPIApi;
    }

    @Override
    public PassApi passApi() {
        return passApi;
    }

    @Override
    public BrandAPIApi brandAPIApi() {
        return brandAPIApi;
    }

    @Override
    public CertificationAPIApi certificationAPIApi() {
        return certificationAPIApi;
    }

    @Override
    public WarehouseAPIApi warehouseAPIApi() {
        return warehouseAPIApi;
    }

    @Override
    public FBOWarehouseApi fboWarehouseApi() {
        return fboWarehouseApi;
    }

    @Override
    public PolygonAPIApi polygonAPIApi() {
        return polygonAPIApi;
    }

    @Override
    public FBOApi fboApi() {
        return fboApi;
    }

    @Override
    public FBOSupplyRequestApi fboSupplyRequestApi() {
        return fboSupplyRequestApi;
    }

    @Override
    public FBOTransportApi fboTransportApi() {
        return fboTransportApi;
    }

    @Override
    public FBSRFBSMarksApi fbsrfbsMarksApi() {
        return fbsrfbsMarksApi;
    }

    @Override
    public DeliveryFBSApi deliveryFBSApi() {
        return deliveryFBSApi;
    }

    @Override
    public DeliveryrFBSApi deliveryrFBSApi() {
        return deliveryrFBSApi;
    }

    @Override
    public FBSApi fbsApi() {
        return fbsApi;
    }

    @Override
    public RFBSReturnsAPIApi rfbsReturnsAPIApi() {
        return rfbsReturnsAPIApi;
    }

    @Override
    public CancellationAPIApi cancellationAPIApi() {
        return cancellationAPIApi;
    }

    @Override
    public ReturnsAPIApi returnsAPIApi() {
        return returnsAPIApi;
    }

    @Override
    public ReturnAPIApi returnAPIApi() {
        return returnAPIApi;
    }

    @Override
    public ChatAPIApi chatAPIApi() {
        return chatAPIApi;
    }

    @Override
    public SupplierAPIApi supplierAPIApi() {
        return supplierAPIApi;
    }

    @Override
    public ReportAPIApi reportAPIApi() {
        return reportAPIApi;
    }

    @Override
    public AnalyticsAPIApi analyticsAPIApi() {
        return analyticsAPIApi;
    }

    @Override
    public FinanceAPIApi financeAPIApi() {
        return financeAPIApi;
    }

    @Override
    public ReceiptApi receiptApi() {
        return receiptApi;
    }

    @Override
    public SellerRatingApi sellerRatingApi() {
        return sellerRatingApi;
    }

    @Override
    public DigitalApi digitalApi() {
        return digitalApi;
    }

    @Override
    public ReviewAPIApi reviewAPIApi() {
        return reviewAPIApi;
    }

    @Override
    public QuestionsAnswersApi questionsAnswersApi() {
        return questionsAnswersApi;
    }

    @Override
    public BetaMethodApi betaMethodApi() {
        return betaMethodApi;
    }

    @Override
    public SupplyOrderAPIApi supplyOrderAPIApi() {
        return supplyOrderAPIApi;
    }

    @Override
    public FBSWarehouseSetupApi fbsWarehouseSetupApi() {
        return fbsWarehouseSetupApi;
    }

    @Override
    public RFBSWarehouseSetupApi rfbsWarehouseSetupApi() {
        return rfbsWarehouseSetupApi;
    }

    @Override
    public SellerActionsApi sellerActionsApi() {
        return sellerActionsApi;
    }

    @Override
    public PromosBetaApi promosBetaApi() {
        return promosBetaApi;
    }

    @Override
    public ReviewAPIBetaApi reviewAPIBetaApi() {
        return reviewAPIBetaApi;
    }

    @Override
    public DraftDirectFBPApi draftDirectFBPApi() {
        return draftDirectFBPApi;
    }

    @Override
    public DraftDropOffFBPApi draftDropOffFBPApi() {
        return draftDropOffFBPApi;
    }

    @Override
    public OrderDirectFBPApi orderDirectFBPApi() {
        return orderDirectFBPApi;
    }

    @Override
    public DeliveryFBPApi deliveryFBPApi() {
        return deliveryFBPApi;
    }

    @Override
    public DraftPickupFBPApi draftPickupFBPApi() {
        return draftPickupFBPApi;
    }

    @Override
    public DeliveryFBPDraftApi deliveryFBPDraftApi() {
        return deliveryFBPDraftApi;
    }

    @Override
    public OrderDropOffFBPApi orderDropOffFBPApi() {
        return orderDropOffFBPApi;
    }

    @Override
    public OrderPickupFBPApi orderPickupFBPApi() {
        return orderPickupFBPApi;
    }

    @Override
    public CarriageAPIApi carriageAPIApi() {
        return carriageAPIApi;
    }

    @Override
    public PremiumApi premiumApi() {
        return premiumApi;
    }

    @Override
    public CancelReasonAPIApi cancelReasonAPIApi() {
        return cancelReasonAPIApi;
    }

    @Override
    public DeliveryAPIApi deliveryAPIApi() {
        return deliveryAPIApi;
    }

    @Override
    public OrderAPIApi orderAPIApi() {
        return orderAPIApi;
    }

    @Override
    public FBOPostingAPIApi fboPostingAPIApi() {
        return fboPostingAPIApi;
    }

    @Override
    public NotificationApi notificationApi() {
        return notificationApi;
    }

    // ------------------------------------------------------------------ 通用兜底

    @Override
    public <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException {
        return executor.post(path, body, responseType);
    }

    @Override
    public OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException {
        return executor.post(path, body);
    }

    @Override
    public String postRaw(String path, Object body) throws OzonErrorException {
        return executor.postRaw(path, body);
    }

    @Override
    public void setMaxRetryTimes(int maxRetryTimes) {
        executor.setMaxRetryTimes(maxRetryTimes);
    }

    @Override
    public void setRetrySleepMillis(long retrySleepMillis) {
        executor.setRetrySleepMillis(retrySleepMillis);
    }

    @Override
    public com.syt.ozon4j.core.http.HttpClientKind getHttpClientKind() {
        return executor.kind();
    }

    @Override
    public void close() {
        executor.close();
    }
}
