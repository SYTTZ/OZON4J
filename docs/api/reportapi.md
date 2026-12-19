# ReportAPI（报表）

> 报表：该服务共 **12** 个接口。
> Java 访问器：`client.seller().reportAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/report/info`](#报表信息) | 报表信息 |
| `POST` | [`/v1/report/list`](#报表列表) | 报表列表 |
| `POST` | [`/v1/report/products/create`](#商品报表) | 商品报表 |
| `POST` | [`/v2/report/returns/create`](#返回报表) | 返回报表 |
| `POST` | [`/v1/report/postings/create`](#发送报表) | 发送报表 |
| `POST` | [`/v1/finance/cash-flow-statement/list`](#财务报表) | 财务报表 |
| `POST` | [`/v1/report/discounted/create`](#估值的商品报表) | 估值的商品报表 |
| `POST` | [`/v1/report/warehouse/stock`](#关于fbs仓库剩余情况的报表) | 关于FBS仓库剩余情况的报表 |
| `POST` | [`/v1/report/placement/by-products/create`](#获得关于货物放置价值的报表) | 获得关于货物放置价值的报表 |
| `POST` | [`/v1/report/placement/by-supplies/create`](#获取出货的定位成本报表) | 获取出货的定位成本报表 |
| `POST` | [`/v1/report/marked-products-sales/create`](#创建标记的商品销售报表) | 创建标记的商品销售报表 |
| `POST` | [`/v1/report/realization/posting/create`](#获取销售后的商品报表) | 获取销售后的商品报表 |

---

## 报表信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/info` |
| OperationId | `ReportAPI_ReportInfo` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.ReportReportInfoRequest request = io.github.syttz.ozon4j.model.reportapi.ReportReportInfoRequest.builder()
        .code("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.ReportReportInfoResponse response = client.seller().reportAPIApi().reportInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.ReportReportInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `code` | `code` | String | 是 | 报表的唯一标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.ReportReportInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 报表列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/list` |
| OperationId | `ReportAPI_ReportList` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.ReportReportListRequest request = io.github.syttz.ozon4j.model.reportapi.ReportReportListRequest.builder()
        .page(123L)
        .page_size(123L)
        .report_type(ReportListRequestReportType.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.ReportReportListResponse response = client.seller().reportAPIApi().reportList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.ReportReportListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Integer | 是 | 页面号码. |
| `page_size` | `page_size` | Integer | 是 | 页面上的值数: - 默认的值为  100, - 最大值为  1000. |
| `report_type` | `report_type` | io.github.syttz.ozon4j.model.reportapi.ReportListRequestReportType |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.ReportReportListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/products/create` |
| OperationId | `ReportAPI_CreateCompanyProductsReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequest request = io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequest.builder()
        .language(ReportLanguage.builder().build())
        .offer_id(List.of())
        .search("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse response = client.seller().reportAPIApi().createCompanyProductsReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `language` | `language` | io.github.syttz.ozon4j.model.reportapi.ReportLanguage |  |  |
| `offer_id` | `offer_id` | List<String> |  | 卖家系统中的商品标识符 |
| `search` | `search` | String |  | 搜索记录内容,检查是否存在. |
| `sku` | `sku` | List<Long> |  | 在 Ozon  SKU 系统中的商品标识符. |
| `visibility` | `visibility` | io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequestVisibility |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 返回报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/report/returns/create` |
| OperationId | `ReportAPI_ReportReturnsCreate` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateRequest request = io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateRequest.builder()
        .filter(V2ReportReturnsCreateRequestFilter.builder().build())
        .language(ReportLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateResponse response = client.seller().reportAPIApi().reportReturnsCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateRequestFilter | 是 | 光器. |
| `language` | `language` | io.github.syttz.ozon4j.model.reportapi.ReportLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发送报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/postings/create` |
| OperationId | `ReportAPI_CreateCompanyPostingsReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequest request = io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequest.builder()
        .filter(ReportCreateCompanyPostingsReportRequestFilter.builder().build())
        .language(ReportLanguage.builder().build())
        .with(CreateCompanyPostingsReportRequestWith.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse response = client.seller().reportAPIApi().createCompanyPostingsReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequestFilter | 是 |  |
| `language` | `language` | io.github.syttz.ozon4j.model.reportapi.ReportLanguage |  |  |
| `with` | `with` | io.github.syttz.ozon4j.model.reportapi.CreateCompanyPostingsReportRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 财务报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/cash-flow-statement/list` |
| OperationId | `FinanceAPI_FinanceCashFlowStatementList` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListRequest request = io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListRequest.builder()
        .date(Financev3Period.builder().build())
        .page(123L)
        .with_details(true)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse response = client.seller().reportAPIApi().financeCashFlowStatementList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | io.github.syttz.ozon4j.model.reportapi.Financev3Period | 是 |  |
| `page` | `page` | Integer | 是 | 查询中返回的页面号码. |
| `with_details` | `with_details` | Boolean |  | 如果需要添加更多的参数来回答，则为 `true` |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 估值的商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/discounted/create` |
| OperationId | `ReportAPI_CreateDiscountedReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.reportapi.ReportCreateDiscountedResponse response = client.seller().reportAPIApi().createDiscountedReport();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.ReportCreateDiscountedResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 关于FBS仓库剩余情况的报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/warehouse/stock` |
| OperationId | `ReportAPI_CreateStockByWarehouseReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V1CreateStockByWarehouseReportRequest request = io.github.syttz.ozon4j.model.reportapi.V1CreateStockByWarehouseReportRequest.builder()
        .language(ReportLanguage.builder().build())
        .warehouseId(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse response = client.seller().reportAPIApi().createStockByWarehouseReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V1CreateStockByWarehouseReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `language` | `language` | io.github.syttz.ozon4j.model.reportapi.ReportLanguage |  |  |
| `warehouseId` | `warehouseId` | List<Long> | 是 | 仓库标识符. 查询中的值限制. 最多是50. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得关于货物放置价值的报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/placement/by-products/create` |
| OperationId | `CreatePlacementByProductsReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportRequest request = io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse response = client.seller().reportAPIApi().createPlacementByProductsReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 报表期开始日期以`YYYY-MM-DD`格式. |
| `date_to` | `date_to` | String | 是 | 报表期结束日期,以`YYYY-MM-DD`格式. 最长期  31天. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取出货的定位成本报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/placement/by-supplies/create` |
| OperationId | `CreatePlacementBySuppliesReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportRequest request = io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse response = client.seller().reportAPIApi().createPlacementBySuppliesReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 报表期开始日期以`YYYY-MM-DD`格式. |
| `date_to` | `date_to` | String | 是 | 报表期结束日期,以`YYYY-MM-DD`格式. 最长期  31天. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建标记的商品销售报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/marked-products-sales/create` |
| OperationId | `CreateCompanyMarkedProductsSalesReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.V1ReportMarkedProductsSalesCreateRequest request = io.github.syttz.ozon4j.model.reportapi.V1ReportMarkedProductsSalesCreateRequest.builder()
        .date(ReportMarkedProductsSalesCreateRequestDate.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse response = client.seller().reportAPIApi().createCompanyMarkedProductsSalesReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.V1ReportMarkedProductsSalesCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | io.github.syttz.ozon4j.model.reportapi.ReportMarkedProductsSalesCreateRequestDate |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取销售后的商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/report/realization/posting/create` |
| OperationId | `CreateCompanyFinanceRealizationPostingReport` |
| 服务 | `ReportAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportRequest request = io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportRequest.builder()
        .month(123L)
        .year(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse response = client.seller().reportAPIApi().createCompanyFinanceRealizationPostingReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `month` | `month` | Integer | 是 | 一个月. |
| `year` | `year` | Integer | 是 | 一年. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

