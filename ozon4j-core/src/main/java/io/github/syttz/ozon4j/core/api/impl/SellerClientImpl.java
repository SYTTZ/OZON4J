package io.github.syttz.ozon4j.core.api.impl;

import io.github.syttz.ozon4j.core.api.SellerClient;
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
 * SellerClient 的默认实现：把方法委托给 {@link OzonClientImpl} 已构造好的 Seller 子 Service。
 *
 * <p>这样同一个业务子服务实例被门面与子类型共享，不会重复构造。</p>
 */
public final class SellerClientImpl implements SellerClient {

    private final OzonClientImpl delegate;

    public SellerClientImpl(OzonClientImpl delegate) {
        this.delegate = delegate;
    }

    @Override
    public APIkeyApi apIkeyApi() {
        return delegate.apIkeyApi();
    }

    @Override
    public SellerInfoApi sellerInfoApi() {
        return delegate.sellerInfoApi();
    }

    @Override
    public CategoryAPIApi categoryAPIApi() {
        return delegate.categoryAPIApi();
    }

    @Override
    public ProductAPIApi productAPIApi() {
        return delegate.productAPIApi();
    }

    @Override
    public BarcodeAPIApi barcodeAPIApi() {
        return delegate.barcodeAPIApi();
    }

    @Override
    public PricesStocksAPIApi pricesStocksAPIApi() {
        return delegate.pricesStocksAPIApi();
    }

    @Override
    public PromosApi promosApi() {
        return delegate.promosApi();
    }

    @Override
    public PricingStrategyAPIApi pricingStrategyAPIApi() {
        return delegate.pricingStrategyAPIApi();
    }

    @Override
    public PassApi passApi() {
        return delegate.passApi();
    }

    @Override
    public BrandAPIApi brandAPIApi() {
        return delegate.brandAPIApi();
    }

    @Override
    public CertificationAPIApi certificationAPIApi() {
        return delegate.certificationAPIApi();
    }

    @Override
    public WarehouseAPIApi warehouseAPIApi() {
        return delegate.warehouseAPIApi();
    }

    @Override
    public FBOWarehouseApi fboWarehouseApi() {
        return delegate.fboWarehouseApi();
    }

    @Override
    public PolygonAPIApi polygonAPIApi() {
        return delegate.polygonAPIApi();
    }

    @Override
    public FBOApi fboApi() {
        return delegate.fboApi();
    }

    @Override
    public FBOSupplyRequestApi fboSupplyRequestApi() {
        return delegate.fboSupplyRequestApi();
    }

    @Override
    public FBOTransportApi fboTransportApi() {
        return delegate.fboTransportApi();
    }

    @Override
    public FBSRFBSMarksApi fbsrfbsMarksApi() {
        return delegate.fbsrfbsMarksApi();
    }

    @Override
    public DeliveryFBSApi deliveryFBSApi() {
        return delegate.deliveryFBSApi();
    }

    @Override
    public DeliveryrFBSApi deliveryrFBSApi() {
        return delegate.deliveryrFBSApi();
    }

    @Override
    public FBSApi fbsApi() {
        return delegate.fbsApi();
    }

    @Override
    public RFBSReturnsAPIApi rfbsReturnsAPIApi() {
        return delegate.rfbsReturnsAPIApi();
    }

    @Override
    public CancellationAPIApi cancellationAPIApi() {
        return delegate.cancellationAPIApi();
    }

    @Override
    public ReturnsAPIApi returnsAPIApi() {
        return delegate.returnsAPIApi();
    }

    @Override
    public ReturnAPIApi returnAPIApi() {
        return delegate.returnAPIApi();
    }

    @Override
    public ChatAPIApi chatAPIApi() {
        return delegate.chatAPIApi();
    }

    @Override
    public SupplierAPIApi supplierAPIApi() {
        return delegate.supplierAPIApi();
    }

    @Override
    public ReportAPIApi reportAPIApi() {
        return delegate.reportAPIApi();
    }

    @Override
    public AnalyticsAPIApi analyticsAPIApi() {
        return delegate.analyticsAPIApi();
    }

    @Override
    public FinanceAPIApi financeAPIApi() {
        return delegate.financeAPIApi();
    }

    @Override
    public ReceiptApi receiptApi() {
        return delegate.receiptApi();
    }

    @Override
    public SellerRatingApi sellerRatingApi() {
        return delegate.sellerRatingApi();
    }

    @Override
    public DigitalApi digitalApi() {
        return delegate.digitalApi();
    }

    @Override
    public ReviewAPIApi reviewAPIApi() {
        return delegate.reviewAPIApi();
    }

    @Override
    public QuestionsAnswersApi questionsAnswersApi() {
        return delegate.questionsAnswersApi();
    }

    @Override
    public BetaMethodApi betaMethodApi() {
        return delegate.betaMethodApi();
    }

    @Override
    public SupplyOrderAPIApi supplyOrderAPIApi() {
        return delegate.supplyOrderAPIApi();
    }

    @Override
    public FBSWarehouseSetupApi fbsWarehouseSetupApi() {
        return delegate.fbsWarehouseSetupApi();
    }

    @Override
    public RFBSWarehouseSetupApi rfbsWarehouseSetupApi() {
        return delegate.rfbsWarehouseSetupApi();
    }

    @Override
    public SellerActionsApi sellerActionsApi() {
        return delegate.sellerActionsApi();
    }

    @Override
    public PromosBetaApi promosBetaApi() {
        return delegate.promosBetaApi();
    }

    @Override
    public ReviewAPIBetaApi reviewAPIBetaApi() {
        return delegate.reviewAPIBetaApi();
    }

    @Override
    public DraftDirectFBPApi draftDirectFBPApi() {
        return delegate.draftDirectFBPApi();
    }

    @Override
    public DraftDropOffFBPApi draftDropOffFBPApi() {
        return delegate.draftDropOffFBPApi();
    }

    @Override
    public OrderDirectFBPApi orderDirectFBPApi() {
        return delegate.orderDirectFBPApi();
    }

    @Override
    public DeliveryFBPApi deliveryFBPApi() {
        return delegate.deliveryFBPApi();
    }

    @Override
    public DraftPickupFBPApi draftPickupFBPApi() {
        return delegate.draftPickupFBPApi();
    }

    @Override
    public DeliveryFBPDraftApi deliveryFBPDraftApi() {
        return delegate.deliveryFBPDraftApi();
    }

    @Override
    public OrderDropOffFBPApi orderDropOffFBPApi() {
        return delegate.orderDropOffFBPApi();
    }

    @Override
    public OrderPickupFBPApi orderPickupFBPApi() {
        return delegate.orderPickupFBPApi();
    }

    @Override
    public CarriageAPIApi carriageAPIApi() {
        return delegate.carriageAPIApi();
    }

    @Override
    public PremiumApi premiumApi() {
        return delegate.premiumApi();
    }

    @Override
    public CancelReasonAPIApi cancelReasonAPIApi() {
        return delegate.cancelReasonAPIApi();
    }

    @Override
    public DeliveryAPIApi deliveryAPIApi() {
        return delegate.deliveryAPIApi();
    }

    @Override
    public OrderAPIApi orderAPIApi() {
        return delegate.orderAPIApi();
    }

    @Override
    public FBOPostingAPIApi fboPostingAPIApi() {
        return delegate.fboPostingAPIApi();
    }

    @Override
    public NotificationApi notificationApi() {
        return delegate.notificationApi();
    }

}
