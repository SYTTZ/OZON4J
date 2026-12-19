package io.github.syttz.ozon4j.core.api.impl;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.analyticsapi.AnalyticsAPIApi;
import io.github.syttz.ozon4j.core.api.analyticsapi.impl.AnalyticsAPIApiImpl;
import io.github.syttz.ozon4j.core.api.apikey.APIkeyApi;
import io.github.syttz.ozon4j.core.api.apikey.impl.APIkeyApiImpl;
import io.github.syttz.ozon4j.core.api.barcodeapi.BarcodeAPIApi;
import io.github.syttz.ozon4j.core.api.barcodeapi.impl.BarcodeAPIApiImpl;
import io.github.syttz.ozon4j.core.api.betamethod.BetaMethodApi;
import io.github.syttz.ozon4j.core.api.betamethod.impl.BetaMethodApiImpl;
import io.github.syttz.ozon4j.core.api.brandapi.BrandAPIApi;
import io.github.syttz.ozon4j.core.api.brandapi.impl.BrandAPIApiImpl;
import io.github.syttz.ozon4j.core.api.cancellationapi.CancellationAPIApi;
import io.github.syttz.ozon4j.core.api.cancellationapi.impl.CancellationAPIApiImpl;
import io.github.syttz.ozon4j.core.api.cancelreason.CancelReasonAPIApi;
import io.github.syttz.ozon4j.core.api.cancelreason.impl.CancelReasonAPIApiImpl;
import io.github.syttz.ozon4j.core.api.carriageapi.CarriageAPIApi;
import io.github.syttz.ozon4j.core.api.carriageapi.impl.CarriageAPIApiImpl;
import io.github.syttz.ozon4j.core.api.categoryapi.CategoryAPIApi;
import io.github.syttz.ozon4j.core.api.categoryapi.impl.CategoryAPIApiImpl;
import io.github.syttz.ozon4j.core.api.certificationapi.CertificationAPIApi;
import io.github.syttz.ozon4j.core.api.certificationapi.impl.CertificationAPIApiImpl;
import io.github.syttz.ozon4j.core.api.chatapi.ChatAPIApi;
import io.github.syttz.ozon4j.core.api.chatapi.impl.ChatAPIApiImpl;
import io.github.syttz.ozon4j.core.api.deliveryapi.DeliveryAPIApi;
import io.github.syttz.ozon4j.core.api.deliveryapi.impl.DeliveryAPIApiImpl;
import io.github.syttz.ozon4j.core.api.deliveryfbp.DeliveryFBPApi;
import io.github.syttz.ozon4j.core.api.deliveryfbp.impl.DeliveryFBPApiImpl;
import io.github.syttz.ozon4j.core.api.deliveryfbpdraft.DeliveryFBPDraftApi;
import io.github.syttz.ozon4j.core.api.deliveryfbpdraft.impl.DeliveryFBPDraftApiImpl;
import io.github.syttz.ozon4j.core.api.deliveryfbs.DeliveryFBSApi;
import io.github.syttz.ozon4j.core.api.deliveryfbs.impl.DeliveryFBSApiImpl;
import io.github.syttz.ozon4j.core.api.deliveryrfbs.DeliveryrFBSApi;
import io.github.syttz.ozon4j.core.api.deliveryrfbs.impl.DeliveryrFBSApiImpl;
import io.github.syttz.ozon4j.core.api.digital.DigitalApi;
import io.github.syttz.ozon4j.core.api.digital.impl.DigitalApiImpl;
import io.github.syttz.ozon4j.core.api.draftdirect.DraftDirectFBPApi;
import io.github.syttz.ozon4j.core.api.draftdirect.impl.DraftDirectFBPApiImpl;
import io.github.syttz.ozon4j.core.api.draftdrop.DraftDropOffFBPApi;
import io.github.syttz.ozon4j.core.api.draftdrop.impl.DraftDropOffFBPApiImpl;
import io.github.syttz.ozon4j.core.api.draftpickup.DraftPickupFBPApi;
import io.github.syttz.ozon4j.core.api.draftpickup.impl.DraftPickupFBPApiImpl;
import io.github.syttz.ozon4j.core.api.fbo.FBOApi;
import io.github.syttz.ozon4j.core.api.fbo.impl.FBOApiImpl;
import io.github.syttz.ozon4j.core.api.fboposting.FBOPostingAPIApi;
import io.github.syttz.ozon4j.core.api.fboposting.impl.FBOPostingAPIApiImpl;
import io.github.syttz.ozon4j.core.api.fbosupply.FBOSupplyRequestApi;
import io.github.syttz.ozon4j.core.api.fbosupply.impl.FBOSupplyRequestApiImpl;
import io.github.syttz.ozon4j.core.api.fbotransport.FBOTransportApi;
import io.github.syttz.ozon4j.core.api.fbotransport.impl.FBOTransportApiImpl;
import io.github.syttz.ozon4j.core.api.fbowarehouse.FBOWarehouseApi;
import io.github.syttz.ozon4j.core.api.fbowarehouse.impl.FBOWarehouseApiImpl;
import io.github.syttz.ozon4j.core.api.fbs.FBSApi;
import io.github.syttz.ozon4j.core.api.fbs.impl.FBSApiImpl;
import io.github.syttz.ozon4j.core.api.fbsr.FBSRFBSMarksApi;
import io.github.syttz.ozon4j.core.api.fbsr.impl.FBSRFBSMarksApiImpl;
import io.github.syttz.ozon4j.core.api.fbswarehouse.FBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.api.fbswarehouse.impl.FBSWarehouseSetupApiImpl;
import io.github.syttz.ozon4j.core.api.financeapi.FinanceAPIApi;
import io.github.syttz.ozon4j.core.api.financeapi.impl.FinanceAPIApiImpl;
import io.github.syttz.ozon4j.core.api.notification.NotificationApi;
import io.github.syttz.ozon4j.core.api.notification.impl.NotificationApiImpl;
import io.github.syttz.ozon4j.core.api.orderapi.OrderAPIApi;
import io.github.syttz.ozon4j.core.api.orderapi.impl.OrderAPIApiImpl;
import io.github.syttz.ozon4j.core.api.orderdirect.OrderDirectFBPApi;
import io.github.syttz.ozon4j.core.api.orderdirect.impl.OrderDirectFBPApiImpl;
import io.github.syttz.ozon4j.core.api.orderdrop.OrderDropOffFBPApi;
import io.github.syttz.ozon4j.core.api.orderdrop.impl.OrderDropOffFBPApiImpl;
import io.github.syttz.ozon4j.core.api.orderpickup.OrderPickupFBPApi;
import io.github.syttz.ozon4j.core.api.orderpickup.impl.OrderPickupFBPApiImpl;
import io.github.syttz.ozon4j.core.api.pass.PassApi;
import io.github.syttz.ozon4j.core.api.pass.impl.PassApiImpl;
import io.github.syttz.ozon4j.core.api.polygonapi.PolygonAPIApi;
import io.github.syttz.ozon4j.core.api.polygonapi.impl.PolygonAPIApiImpl;
import io.github.syttz.ozon4j.core.api.premium.PremiumApi;
import io.github.syttz.ozon4j.core.api.premium.impl.PremiumApiImpl;
import io.github.syttz.ozon4j.core.api.pricesstocks.PricesStocksAPIApi;
import io.github.syttz.ozon4j.core.api.pricesstocks.impl.PricesStocksAPIApiImpl;
import io.github.syttz.ozon4j.core.api.pricingstrategy.PricingStrategyAPIApi;
import io.github.syttz.ozon4j.core.api.pricingstrategy.impl.PricingStrategyAPIApiImpl;
import io.github.syttz.ozon4j.core.api.productapi.ProductAPIApi;
import io.github.syttz.ozon4j.core.api.productapi.impl.ProductAPIApiImpl;
import io.github.syttz.ozon4j.core.api.promos.PromosApi;
import io.github.syttz.ozon4j.core.api.promos.impl.PromosApiImpl;
import io.github.syttz.ozon4j.core.api.promosbeta.PromosBetaApi;
import io.github.syttz.ozon4j.core.api.promosbeta.impl.PromosBetaApiImpl;
import io.github.syttz.ozon4j.core.api.questionsanswers.QuestionsAnswersApi;
import io.github.syttz.ozon4j.core.api.questionsanswers.impl.QuestionsAnswersApiImpl;
import io.github.syttz.ozon4j.core.api.receipt.ReceiptApi;
import io.github.syttz.ozon4j.core.api.receipt.impl.ReceiptApiImpl;
import io.github.syttz.ozon4j.core.api.reportapi.ReportAPIApi;
import io.github.syttz.ozon4j.core.api.reportapi.impl.ReportAPIApiImpl;
import io.github.syttz.ozon4j.core.api.returnapi.ReturnAPIApi;
import io.github.syttz.ozon4j.core.api.returnapi.impl.ReturnAPIApiImpl;
import io.github.syttz.ozon4j.core.api.returnsapi.ReturnsAPIApi;
import io.github.syttz.ozon4j.core.api.returnsapi.impl.ReturnsAPIApiImpl;
import io.github.syttz.ozon4j.core.api.reviewapi.ReviewAPIApi;
import io.github.syttz.ozon4j.core.api.reviewapi.impl.ReviewAPIApiImpl;
import io.github.syttz.ozon4j.core.api.reviewapibeta.ReviewAPIBetaApi;
import io.github.syttz.ozon4j.core.api.reviewapibeta.impl.ReviewAPIBetaApiImpl;
import io.github.syttz.ozon4j.core.api.rfbs.RFBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.api.rfbs.impl.RFBSWarehouseSetupApiImpl;
import io.github.syttz.ozon4j.core.api.rfbsreturns.RFBSReturnsAPIApi;
import io.github.syttz.ozon4j.core.api.rfbsreturns.impl.RFBSReturnsAPIApiImpl;
import io.github.syttz.ozon4j.core.api.selleractions.SellerActionsApi;
import io.github.syttz.ozon4j.core.api.selleractions.impl.SellerActionsApiImpl;
import io.github.syttz.ozon4j.core.api.sellerinfo.SellerInfoApi;
import io.github.syttz.ozon4j.core.api.sellerinfo.impl.SellerInfoApiImpl;
import io.github.syttz.ozon4j.core.api.sellerrating.SellerRatingApi;
import io.github.syttz.ozon4j.core.api.sellerrating.impl.SellerRatingApiImpl;
import io.github.syttz.ozon4j.core.api.supplierapi.SupplierAPIApi;
import io.github.syttz.ozon4j.core.api.supplierapi.impl.SupplierAPIApiImpl;
import io.github.syttz.ozon4j.core.api.supplyorder.SupplyOrderAPIApi;
import io.github.syttz.ozon4j.core.api.supplyorder.impl.SupplyOrderAPIApiImpl;
import io.github.syttz.ozon4j.core.api.warehouseapi.WarehouseAPIApi;
import io.github.syttz.ozon4j.core.api.warehouseapi.impl.WarehouseAPIApiImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import java.io.IOException;

/**
 * OzonClient 的默认实现：OkHttp 异步 + Result 返回，失败不抛异常。
 */
public class OzonClientImpl implements OzonClient {

    private final OzonHttpClient executor;
    private final io.github.syttz.ozon4j.core.config.OzonClientConfig clientConfig;
    /** Seller 子类型（与门面共享同一批 service 实例）。 */
    private final io.github.syttz.ozon4j.core.api.SellerClient seller;
    /** Performance 子类型；懒加载，仅当配置了 Performance 凭据时构建。 */
    private volatile io.github.syttz.ozon4j.core.api.PerformanceClient performance;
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
        this(executorOf(config), config);
    }

    /** 直接传入自定义实现（自定义代理/连接池/SSLContext 时使用）。 */
    public OzonClientImpl(io.github.syttz.ozon4j.core.http.OzonHttpClient executor) {
        this(executor, null);
    }

    private static io.github.syttz.ozon4j.core.http.OzonHttpClient executorOf(OzonClientConfig config) {
        return OzonHttpClients.create(config);
    }

    private OzonClientImpl(io.github.syttz.ozon4j.core.http.OzonHttpClient executor, OzonClientConfig config) {
        this.executor = executor;
        this.clientConfig = config;
        this.seller = new SellerClientImpl(this);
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
    public io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind() {
        return executor.kind();
    }

    @Override
    public io.github.syttz.ozon4j.core.api.SellerClient seller() {
        return seller;
    }

    @Override
    public io.github.syttz.ozon4j.core.api.PerformanceClient performance() {
        var p = performance;
        if (p == null) {
            synchronized (this) {
                p = performance;
                if (p == null) {
                    p = buildPerformance();
                    performance = p;
                }
            }
        }
        return p;
    }

    /**
     * 构建 Performance 子客户端：用 Performance 自己的地址与 OAuth2 令牌。
     *
     * <p>需要一个独立的 {@link io.github.syttz.ozon4j.core.http.OzonHttpClient}：
     * baseUrl 指向 Performance、鉴权用动态 Bearer 令牌（而不是 Seller 的 Client-Id + Api-Key）。</p>
     */
    private io.github.syttz.ozon4j.core.api.PerformanceClient buildPerformance() {
        if (clientConfig == null || !clientConfig.hasPerformance()) {
            throw new IllegalStateException(
                    "未配置 Performance 凭据：请在 OzonClientConfig 上设置 "
                            + "performanceClientId(...) 与 performanceClientSecret(...)"
                            + "（Ozon 卖家后台 → 设置 → API 密钥 → Performance 页签）");
        }
        var tokenProvider = new io.github.syttz.ozon4j.core.http.PerformanceTokenProvider(
                clientConfig.resolvePerformanceBaseUrl(),
                clientConfig.getPerformanceClientId(),
                clientConfig.getPerformanceClientSecret(),
                clientConfig.getPerformanceHttpTimeout(),
                clientConfig.getPerformanceTokenRefreshMargin());
        var perfConfig = io.github.syttz.ozon4j.core.config.OzonClientConfig.builder()
                .baseUrl(clientConfig.resolvePerformanceBaseUrl())
                .accessToken("__performance_dynamic__")
                .tokenSupplier(tokenProvider::token)
                .httpClientKind(clientConfig.getHttpClientKind())
                // 不传 tokenSupplier 时的默认语义：保留重试/超时等
                .callTimeout(clientConfig.getCallTimeout())
                .maxRetries(clientConfig.getMaxRetries())
                .retryBaseMillis(clientConfig.getRetryBaseMillis())
                .build();
        var perfHttp = OzonHttpClients.create(perfConfig);
        return new PerformanceClientImpl(perfHttp);
    }

    @Override
    public void close() {
        executor.close();
    }
}
