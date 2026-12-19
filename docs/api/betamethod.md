# BetaMethod（其他方法）

> 其他方法：该服务共 **28** 个接口。
> Java 访问器：`client.seller().betaMethodApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/analytics/manage/stocks`](#剩余管理) | 剩余管理 |
| `POST` | [`/v1/analytics/decommissioned-goods`](#获取已扣除的商品报表) | 获取已扣除的商品报表 |
| `POST` | [`/v1/analytics/category/comparison`](#获取类目比较信息) | 获取类目比较信息 |
| `POST` | [`/v1/removal/from-supply/list`](#输出和利用的fbo报表) | 输出和利用的FBO报表 |
| `POST` | [`/v1/removal/from-stock/list`](#关于从fbo流出和利用的报表) | 关于从FBO流出和利用的报表 |
| `POST` | [`/v1/product/stairway-discount/by-quantity/set`](#管理数量折扣) | 管理数量折扣 |
| `POST` | [`/v1/product/stairway-discount/by-quantity/get`](#获取数量折扣信息) | 获取数量折扣信息 |
| `POST` | [`/v1/finance/balance`](#获得平衡报表) | 获得平衡报表 |
| `POST` | [`/v2/actions/discounts-task/list`](#获取折扣申请名单) | 获取折扣申请名单 |
| `POST` | [`/v1/product/visibility/set`](#调整-ozon-和-ozon-select-窗口上的商品可见性) | 调整 Ozon 和 Ozon Select 窗口上的商品可见性 |
| `POST` | [`/v2/posting/digital/list`](#获取发送列表) | 获取发送列表 |
| `POST` | [`/v1/finance/accrual/postings`](#收到发送费) | 收到发送费 |
| `POST` | [`/v1/finance/accrual/types`](#获取计算指南) | 获取计算指南 |
| `POST` | [`/v1/finance/accrual/by-day`](#获得一天的账单) | 获得一天的账单 |
| `POST` | [`/v1/product/visibility/info`](#获取商品可见性信息) | 获取商品可见性信息 |
| `POST` | [`/v1/posting/fbp/get`](#通过身份标识符获取发送信息) | 通过身份标识符获取发送信息 |
| `POST` | [`/v1/description-category/dependent-attributes`](#获取依赖的特性) | 获取依赖的特性 |
| `POST` | [`/v1/description-category/dependent-attributes/values`](#获取子女特征的可能值) | 获取子女特征的可能值 |
| `POST` | [`/v1/analytics/local-sale/total`](#获取销售本地情况的总体信息) | 获取销售本地情况的总体信息 |
| `POST` | [`/v1/analytics/local-sale/clusters-items/info`](#获取有关集群销售地点的信息) | 获取有关集群销售地点的信息 |
| `POST` | [`/v1/analytics/local-sale/items-clusters/info`](#获取有关产品销售地点的信息) | 获取有关产品销售地点的信息 |
| `POST` | [`/v1/warehouse/rfbs/return-point/list`](#获取-rfbs仓库返回点列表) | 获取 rFBS仓库返回点列表 |
| `POST` | [`/v1/supply-order/shipment-plan-compliance/get`](#获取有关发货计划的执行信息) | 获取有关发货计划的执行信息 |
| `POST` | [`/v1/return/box/get-by-barcode`](#从标签中获取回复盒的信息) | 从标签中获取回复盒的信息 |
| `POST` | [`/v1/product/mismatches/list`](#获取商品的特征不符合) | 获取商品的特征不符合 |
| `POST` | [`/v1/report/finance/realization/list`](#获取销售商品报表号码的清单) | 获取销售商品报表号码的清单 |
| `POST` | [`/v1/report/finance/realization/number/create`](#获取销售商品的报表识别符) | 获取销售商品的报表识别符 |
| `POST` | [`/v1/report/finance/realization/number/posting/create`](#获取按号码销售的商品后订单报表的标识符) | 获取按号码销售的商品后订单报表的标识符 |

---

## 剩余管理

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/manage/stocks` |
| OperationId | `AnalyticsAPI_ManageStocks` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksRequest request = io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksRequest.builder()
        .filter(V1AnalyticsManageStocksRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse response = client.seller().betaMethodApi().manageStocks(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksRequestFilter |  |  |
| `limit` | `limit` | Integer |  | 答案中的数值. |
| `offset` | `offset` | Integer |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取已扣除的商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/decommissioned-goods` |
| OperationId | `AnalyticsDecommissionedGoods` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequest request = io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequest.builder()
        .filter(Analyticsv1AnalyticsDecommissionedGoodsRequestFilter.builder().build())
        .page(123L)
        .page_size(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse response = client.seller().betaMethodApi().analyticsDecommissionedGoods(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequestFilter | 是 |  |
| `page` | `page` | Integer | 是 | 查询中返回的页面号码. |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取类目比较信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/category/comparison` |
| OperationId | `AnalyticsCategoryComparison` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequest request = io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequest.builder()
        .filter(Analyticsv1AnalyticsCategoryComparisonRequestFilter.builder().build())
        .group(Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse response = client.seller().betaMethodApi().analyticsCategoryComparison(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequestFilter |  |  |
| `group` | `group` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum |  |  |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `metric` | `metric` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum |  |  |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `period` | `period` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum | 是 |  |
| `sort` | `sort` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequestSortEnum | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 输出和利用的FBO报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/removal/from-supply/list` |
| OperationId | `GetSupplyReturnsSummaryReport` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportRequest request = io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .last_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse response = client.seller().betaMethodApi().getSupplyReturnsSummaryReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 报表期开始日期以`YYYY-MM-DD`格式. |
| `date_to` | `date_to` | String | 是 | 报表期结束日期以`YYYY-MM-DD`格式. |
| `last_id` | `last_id` | String |  | 页面上最后值的标识符. |
| `limit` | `limit` | Integer | 是 | 答案中的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 关于从FBO流出和利用的报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/removal/from-stock/list` |
| OperationId | `GetSupplierReturnsSummaryReport` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportRequest request = io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .last_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse response = client.seller().betaMethodApi().getSupplierReturnsSummaryReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 报表期开始日期以`YYYY-MM-DD`格式. |
| `date_to` | `date_to` | String | 是 | 报表期结束日期以`YYYY-MM-DD`格式. |
| `last_id` | `last_id` | String |  | 页面上最后值的标识符. |
| `limit` | `limit` | Integer | 是 | 答案中的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 管理数量折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/stairway-discount/by-quantity/set` |
| OperationId | `ProductAPI_SetProductStairwayDiscountByQuantity` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequest request = io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequest.builder()
        .stairways(List.of())
        .suppress_warnings(true)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse response = client.seller().betaMethodApi().setProductStairwayDiscountByQuantity(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `stairways` | `stairways` | List<io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequestStairways> | 是 | 关于商品量折扣的信息. |
| `suppress_warnings` | `suppress_warnings` | Boolean |  | 让`true`忽略警告,并获得折扣. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取数量折扣信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/stairway-discount/by-quantity/get` |
| OperationId | `ProductAPI_GetProductStairwayDiscountByQuantity` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityRequest request = io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse response = client.seller().betaMethodApi().getProductStairwayDiscountByQuantity(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在 Ozon  SKU 系统中的商品标识符列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得平衡报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/balance` |
| OperationId | `GetFinanceBalanceV1` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Request request = io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Request.builder()
        .date_from(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_to(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response response = client.seller().betaMethodApi().getFinanceBalanceV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | OffsetDateTime | 是 | 报表期开始日期以`YYYY-MM-DD`格式. |
| `date_to` | `date_to` | OffsetDateTime | 是 | 报表期结束日期,以`YYYY-MM-DD`格式. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取折扣申请名单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/discounts-task/list` |
| OperationId | `GetDiscountTaskListV2` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Request request = io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Request.builder()
        .last_id(123L)
        .limit(V2GetDiscountTaskListV2RequestLimit.N5)
        .status(V2GetDiscountTaskListV2RequestDiscountTaskStatusEnum.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response response = client.seller().betaMethodApi().getDiscountTaskListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | Long |  | 页面上最后值的标识符. |
| `limit` | `limit` | io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2RequestLimit |  | 页面上最多的申请数量. |
| `status` | `status` | io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2RequestDiscountTaskStatusEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 调整 Ozon 和 Ozon Select 窗口上的商品可见性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/visibility/set` |
| OperationId | `ProductVisibilitySet` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequest request = io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequest.builder()
        .item_placement(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse response = client.seller().betaMethodApi().productVisibilitySet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `item_placement` | `item_placement` | List<io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequestItemPlacement> | 是 | 商品可见性信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/digital/list` |
| OperationId | `PostingDigitalList` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequest request = io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequest.builder()
        .cursor("示例值")
        .filter(Postingv2PostingDigitalListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse response = client.seller().betaMethodApi().postingDigitalList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequestSortDirEnum |  |  |
| `with` | `with` | io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 收到发送费

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/accrual/postings` |
| OperationId | `GetFinanceAccrualPostings` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsRequest request = io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsRequest.builder()
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse response = client.seller().betaMethodApi().getFinanceAccrualPostings(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取计算指南

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/accrual/types` |
| OperationId | `GetFinanceAccrualTypes` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse response = client.seller().betaMethodApi().getFinanceAccrualTypes();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得一天的账单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/accrual/by-day` |
| OperationId | `GetFinanceAccrualByDay` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayRequest request = io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayRequest.builder()
        .date("示例值")
        .last_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse response = client.seller().betaMethodApi().getFinanceAccrualByDay(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 计算日期. 最早的时间是2022年1月1日. 如果输入`last_id`,请输入之前的`date`值. |
| `last_id` | `last_id` | String | 是 | 在页面上最后值的标识符. 在第一个查询时,请空放这个字段. 为了获得下列值,请从前一个查询的答案中输入`last_id`. 标识符寿命为15分钟. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取商品可见性信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/visibility/info` |
| OperationId | `ProductVisibilityInfo` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoRequest request = io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse response = client.seller().betaMethodApi().productVisibilityInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> |  | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 通过身份标识符获取发送信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbp/get` |
| OperationId | `GetFbpPosting` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingRequest request = io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse response = client.seller().betaMethodApi().getFbpPosting(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取依赖的特性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/dependent-attributes` |
| OperationId | `DescriptionCategoryDependentAttributes` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesRequest request = io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesRequest.builder()
        .description_category_id(123L)
        .type_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse response = client.seller().betaMethodApi().descriptionCategoryDependentAttributes(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `description_category_id` | `description_category_id` | Long | 是 | 类目标识符来自 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree). |
| `type_id` | `type_id` | Long |  | 方法中的商品类型标识符 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree). |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取子女特征的可能值

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/dependent-attributes/values` |
| OperationId | `DescriptionCategoryDependentAttributesValues` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest request = io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest.builder()
        .child_attribute_id(123L)
        .cursor("示例值")
        .description_category_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse response = client.seller().betaMethodApi().descriptionCategoryDependentAttributesValues(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `child_attribute_id` | `child_attribute_id` | Long | 是 | 作为一个分类的标识符. |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `description_category_id` | `description_category_id` | Long |  | 类目标识符来自 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree). |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `parent_attribute_id` | `parent_attribute_id` | Long | 是 | 标识器是父母的身份. |
| `type_id` | `type_id` | Long |  | 方法中的商品类型标识符 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree). |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取销售本地情况的总体信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/local-sale/total` |
| OperationId | `AnalyticsLocalSaleTotal` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequest request = io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequest.builder()
        .overpayment_items(Analyticsv1AnalyticsLocalSaleTotalRequestOverpaymentItem.builder().build())
        .period(Analyticsv1AnalyticsLocalSaleTotalRequestPeriod.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse response = client.seller().betaMethodApi().analyticsLocalSaleTotal(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `overpayment_items` | `overpayment_items` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequestOverpaymentItem |  |  |
| `period` | `period` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequestPeriod |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关集群销售地点的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/local-sale/clusters-items/info` |
| OperationId | `AnalyticsLocalSaleClustersItemsInfo` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest request = io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest.builder()
        .filter(Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse response = client.seller().betaMethodApi().analyticsLocalSaleClustersItemsInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 应对货物数量. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关产品销售地点的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/local-sale/items-clusters/info` |
| OperationId | `AnalyticsLocalSaleItemsClustersInfo` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest request = io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest.builder()
        .filter(Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse response = client.seller().betaMethodApi().analyticsLocalSaleItemsClustersInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 应对货物数量. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestSortByEnum |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取 rFBS仓库返回点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/rfbs/return-point/list` |
| OperationId | `WarehouseRfbsReturnPointList` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequest request = io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequest.builder()
        .filters(V1WarehouseRfbsReturnPointListRequestFilters.builder().build())
        .last_id(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse response = client.seller().betaMethodApi().warehouseRfbsReturnPointList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filters` | `filters` | io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequestFilters | 是 |  |
| `last_id` | `last_id` | Long |  | 页面上最后一个值的标识符. |
| `limit` | `limit` | Integer | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关发货计划的执行信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/shipment-plan-compliance/get` |
| OperationId | `SupplyOrderShipmentPlanComplianceGet` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse response = client.seller().betaMethodApi().supplyOrderShipmentPlanComplianceGet();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 从标签中获取回复盒的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/box/get-by-barcode` |
| OperationId | `ReturnAPI_BoxGetByBarcode` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeRequest request = io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeRequest.builder()
        .barcode(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse response = client.seller().betaMethodApi().boxGetByBarcode(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `barcode` | `barcode` | Long | 是 | 返回标签中的条码是 `lozon_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取商品的特征不符合

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/mismatches/list` |
| OperationId | `ProductMismatchesList` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListRequest request = io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse response = client.seller().betaMethodApi().productMismatchesList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符列表 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取销售商品报表号码的清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/finance/realization/list` |
| OperationId | `ReportFinanceRealizationList` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListRequest request = io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListRequest.builder()
        .from("示例值")
        .to("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse response = client.seller().betaMethodApi().reportFinanceRealizationList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `from` | `from` | String | 是 | 报表期开始日期 |
| `to` | `to` | String | 是 | 报表期结束日期. 最长时间是31天. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取销售商品的报表识别符

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/finance/realization/number/create` |
| OperationId | `CreateFinanceRealizationNumberReport` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportRequest request = io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportRequest.builder()
        .number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse response = client.seller().betaMethodApi().createFinanceRealizationNumberReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `number` | `number` | String |  | 通过 [/v1/report/finance/realization/list](#operation/ReportFinanceRealizationList) 获取实现报表号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取按号码销售的商品后订单报表的标识符

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/finance/realization/number/posting/create` |
| OperationId | `CreateFinanceRealizationNumberPostingReport` |
| 服务 | `BetaMethod` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportRequest request = io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportRequest.builder()
        .number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse response = client.seller().betaMethodApi().createFinanceRealizationNumberPostingReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `number` | `number` | String |  | 通过 [/v1/report/finance/realization/list](#operation/ReportFinanceRealizationList) 获取实现报表号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

