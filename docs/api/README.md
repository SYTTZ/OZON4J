# Ozon Seller API 接口文档

> 由 `ozon4j-generator` 自动生成，与 SDK 代码一一对应。
> 文档版本：2.1

共 **57** 个服务、**497** 个接口。

## 快速开始

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 调用示例（详见各服务文档）
V1SellerInfoResponse info = client.seller().sellerInfoApi().sellerInfo();
```

## 服务列表

| 服务 | 中文名 | 接口数 | Java 访问器 | 文档 |
| --- | --- | ---: | --- | --- |
| DeliveryFBS | FBS 发货单 | 29 | {@code deliveryFBSApi} | [deliveryfbs.md](deliveryfbs.md) |
| BetaMethod | 其他方法 | 28 | {@code betaMethodApi} | [betamethod.md](betamethod.md) |
| FboSupplyRequest | FBO 供货申请 | 27 | {@code fboSupplyRequestApi} | [fbosupplyrequest.md](fbosupplyrequest.md) |
| FBS | FBS / rFBS 订单处理 | 25 | {@code fbsApi} | [fbs.md](fbs.md) |
| ProductAPI | 商品上传与更新 | 20 | {@code productAPIApi} | [productapi.md](productapi.md) |
| CertificationAPI | 商品质量证书 | 19 | {@code certificationAPIApi} | [certificationapi.md](certificationapi.md) |
| SellerActions | 卖家活动 | 18 | {@code sellerActionsApi} | [selleractions.md](selleractions.md) |
| FBSWarehouseSetup | FBS 仓库设置 | 17 | {@code fbsWarehouseSetupApi} | [fbswarehousesetup.md](fbswarehousesetup.md) |
| Promos | 促销活动 | 16 | {@code promosApi} | [promos.md](promos.md) |
| FBO | FBO 供货单 | 16 | {@code fboApi} | [fbo.md](fbo.md) |
| CarriageAPI | 货运（Carriage） | 13 | {@code carriageAPIApi} | [carriageapi.md](carriageapi.md) |
| Prices&StocksAPI | 商品价格与库存 | 12 | {@code pricesStocksAPIApi} | [prices-stocksapi.md](prices-stocksapi.md) |
| PricingStrategyAPI | 价格策略 | 12 | {@code pricingStrategyAPIApi} | [pricingstrategyapi.md](pricingstrategyapi.md) |
| ReportAPI | 报表 | 12 | {@code reportAPIApi} | [reportapi.md](reportapi.md) |
| ReviewAPI | 商品评价 | 12 | {@code reviewAPIApi} | [reviewapi.md](reviewapi.md) |
| FBOTransport | FBO 运输货位 | 11 | {@code fboTransportApi} | [fbotransport.md](fbotransport.md) |
| DeliveryFBP | FBP 供货 | 11 | {@code deliveryFBPApi} | [deliveryfbp.md](deliveryfbp.md) |
| WarehouseAPI | FBS / rFBS 仓库 | 10 | {@code warehouseAPIApi} | [warehouseapi.md](warehouseapi.md) |
| FinanceAPI | 财务 | 10 | {@code financeAPIApi} | [financeapi.md](financeapi.md) |
| DraftDirectFBP | FBP 直发草稿 | 10 | {@code draftDirectFBPApi} | [draftdirectfbp.md](draftdirectfbp.md) |
| Premium | Premium 高级方法 | 10 | {@code premiumApi} | [premium.md](premium.md) |
| ReturnAPI | 退货运输 | 8 | {@code returnAPIApi} | [returnapi.md](returnapi.md) |
| Questions&Answers | 商品问答 | 8 | {@code questionsAnswersApi} | [questions-answers.md](questions-answers.md) |
| ReviewAPIBeta | 商品评价（Beta） | 8 | {@code reviewAPIBetaApi} | [reviewapibeta.md](reviewapibeta.md) |
| DraftDropOffFBP | FBP Drop-off 草稿 | 8 | {@code draftDropOffFBPApi} | [draftdropofffbp.md](draftdropofffbp.md) |
| Pass | 通行证（自提预约） | 7 | {@code passApi} | [pass.md](pass.md) |
| PolygonAPI | 配送范围（多边形） | 7 | {@code polygonAPIApi} | [polygonapi.md](polygonapi.md) |
| FBS&rFBSMarks | FBS/rFBS 标记码 | 7 | {@code fbsrfbsMarksApi} | [fbs-rfbsmarks.md](fbs-rfbsmarks.md) |
| DeliveryrFBS | rFBS 发货单 | 7 | {@code deliveryrFBSApi} | [deliveryrfbs.md](deliveryrfbs.md) |
| rFBSWarehouseSetup | rFBS Express 仓库设置 | 7 | {@code rfbsWarehouseSetupApi} | [rfbswarehousesetup.md](rfbswarehousesetup.md) |
| Notification | 通知 | 7 | {@code notificationApi} | [notification.md](notification.md) |
| CategoryAPI | 类目属性与特征 | 5 | {@code categoryAPIApi} | [categoryapi.md](categoryapi.md) |
| OrderDirectFBP | FBP 直发订单 | 5 | {@code orderDirectFBPApi} | [orderdirectfbp.md](orderdirectfbp.md) |
| DraftPickupFBP | FBP Pick-up 草稿 | 5 | {@code draftPickupFBPApi} | [draftpickupfbp.md](draftpickupfbp.md) |
| DeliveryAPI | 配送方法 | 5 | {@code deliveryAPIApi} | [deliveryapi.md](deliveryapi.md) |
| OrderAPI | 订单 | 5 | {@code orderAPIApi} | [orderapi.md](orderapi.md) |
| ReturnsAPI | FBO / FBS 退货 | 4 | {@code returnsAPIApi} | [returnsapi.md](returnsapi.md) |
| SupplierAPI | 供应商 | 4 | {@code supplierAPIApi} | [supplierapi.md](supplierapi.md) |
| SellerRating | 卖家评级 | 4 | {@code sellerRatingApi} | [sellerrating.md](sellerrating.md) |
| SupplyOrderAPI | FBO 供货单与单据 | 4 | {@code supplyOrderAPIApi} | [supplyorderapi.md](supplyorderapi.md) |
| PromosBeta | 促销活动（Beta） | 4 | {@code promosBetaApi} | [promosbeta.md](promosbeta.md) |
| BarcodeAPI | 商品条码 | 3 | {@code barcodeAPIApi} | [barcodeapi.md](barcodeapi.md) |
| RFBSReturnsAPI | rFBS 退货 | 3 | {@code rfbsReturnsAPIApi} | [rfbsreturnsapi.md](rfbsreturnsapi.md) |
| CancellationAPI | 取消订单 | 3 | {@code cancellationAPIApi} | [cancellationapi.md](cancellationapi.md) |
| ChatAPI | 买家聊天 | 3 | {@code chatAPIApi} | [chatapi.md](chatapi.md) |
| AnalyticsAPI | 分析报表 | 3 | {@code analyticsAPIApi} | [analyticsapi.md](analyticsapi.md) |
| Receipt | 收据 | 3 | {@code receiptApi} | [receipt.md](receipt.md) |
| Digital | 数字商品 | 3 | {@code digitalApi} | [digital.md](digital.md) |
| DeliveryFBPDraft | FBP 供货草稿 | 3 | {@code deliveryFBPDraftApi} | [deliveryfbpdraft.md](deliveryfbpdraft.md) |
| OrderDropOffFBP | FBP Drop-off 订单 | 3 | {@code orderDropOffFBPApi} | [orderdropofffbp.md](orderdropofffbp.md) |
| CancelReasonAPI | 取消原因 | 3 | {@code cancelReasonAPIApi} | [cancelreasonapi.md](cancelreasonapi.md) |
| FboPostingAPI | FBO 发货单 | 3 | {@code fboPostingAPIApi} | [fbopostingapi.md](fbopostingapi.md) |
| SellerInfo | 卖家信息 | 2 | {@code sellerInfoApi} | [sellerinfo.md](sellerinfo.md) |
| OrderPickupFBP | FBP Pick-up 订单 | 2 | {@code orderPickupFBPApi} | [orderpickupfbp.md](orderpickupfbp.md) |
| APIkey | API 密钥 | 1 | {@code apIkeyApi} | [apikey.md](apikey.md) |
| BrandAPI | 品牌证书 | 1 | {@code brandAPIApi} | [brandapi.md](brandapi.md) |
| FBOWarehouse | FBO 仓库 | 1 | {@code fboWarehouseApi} | [fbowarehouse.md](fbowarehouse.md) |

## 通用约定

| 项 | 说明 |
| --- | --- |
| Base URL | `https://api-seller.ozon.ru` |
| 认证 | 请求头 `Client-Id` + `Api-Key` |
| 方法 | 绝大多数接口是 `POST`，只有 5 个是 `GET` |
| 时间格式 | ISO 8601 UTC，形如 `2026-01-15T10:00:00Z`（详见各字段 Javadoc） |
| 错误处理 | 失败抛 `OzonErrorException`，含 `getHttpStatus()` / `getError().getErrorCode()` |
| 重试 | 429/5xx 自动重试，可用 `setMaxRetryTimes` 调整 |
