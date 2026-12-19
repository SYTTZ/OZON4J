# FinanceAPI（财务）

> 财务：该服务共 **10** 个接口。
> Java 访问器：`client.seller().financeAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/finance/realization`](#销售商品的报表-2版本) | 销售商品的报表 (2版本) |
| `POST` | [`/v1/finance/realization/posting`](#销售商品的订单后报表) | 销售商品的订单后报表 |
| `POST` | [`/v3/finance/transaction/list`](#交易列表) | 交易列表 |
| `POST` | [`/v3/finance/transaction/totals`](#交易的总额) | 交易的总额 |
| `POST` | [`/v1/finance/document-b2b-sales`](#销售给法人注册表) | 销售给法人注册表 |
| `POST` | [`/v1/finance/document-b2b-sales/json`](#销售注册表为-json-格式的法人) | 销售注册表为 JSON 格式的法人 |
| `POST` | [`/v1/finance/mutual-settlement`](#互联结报表) | 互联结报表 |
| `POST` | [`/v1/finance/products/buyout`](#购买的商品报表) | 购买的商品报表 |
| `POST` | [`/v1/finance/compensation`](#赔偿报表) | 赔偿报表 |
| `POST` | [`/v1/finance/decompensation`](#退款报表) | 退款报表 |

---

## 销售商品的报表 (2版本)

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/finance/realization` |
| OperationId | `FinanceAPI_GetRealizationReportV2` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportRequestV2 request = io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportRequestV2.builder()
        .month(123L)
        .year(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportResponseV2 response = client.seller().financeAPIApi().getRealizationReportV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportRequestV2`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `month` | `month` | Integer | 是 | 一个月. |
| `year` | `year` | Integer | 是 | 一年. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportResponseV2`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 销售商品的订单后报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/realization/posting` |
| OperationId | `FinanceAPI_GetRealizationReportV1` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingRequest request = io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingRequest.builder()
        .month(123L)
        .year(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingResponse response = client.seller().financeAPIApi().getRealizationReportV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `month` | `month` | Integer | 是 | 一个月. |
| `year` | `year` | Integer | 是 | 一年. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 交易列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/finance/transaction/list` |
| OperationId | `FinanceAPI_FinanceTransactionListV3` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Request request = io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Request.builder()
        .filter(FinanceTransactionListV3RequestFilter.builder().build())
        .page(123L)
        .page_size(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Response response = client.seller().financeAPIApi().financeTransactionListV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.financeapi.FinanceTransactionListV3RequestFilter |  |  |
| `page` | `page` | Long | 是 | 查询中返回的页面号码. |
| `page_size` | `page_size` | Long | 是 | 页面上的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 交易的总额

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/finance/transaction/totals` |
| OperationId | `FinanceAPI_FinanceTransactionTotalV3` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Request request = io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Request.builder()
        .date(FinanceTransactionTotalsV3RequestDate.builder().build())
        .posting_number("示例值")
        .transaction_type("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Response response = client.seller().financeAPIApi().financeTransactionTotalV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | io.github.syttz.ozon4j.model.financeapi.FinanceTransactionTotalsV3RequestDate |  |  |
| `posting_number` | `posting_number` | String |  | 发货单号. |
| `transaction_type` | `transaction_type` | String |  | 运营类型: - `all` 所有, - `orders` 订单, - `returns` 退款和取消, - `services` 服务费, - `compensation` 补偿, - `transferDelivery` 运输成本,... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 销售给法人注册表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/document-b2b-sales` |
| OperationId | `ReportAPI_CreateDocumentB2BSalesReport` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesReportRequest request = io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesReportRequest.builder()
        .date("示例值")
        .language(CommonLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse response = client.seller().financeAPIApi().createDocumentB2BSalesReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 报表期为`YYYY-MM`. |
| `language` | `language` | io.github.syttz.ozon4j.model.financeapi.CommonLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 销售注册表为 JSON 格式的法人

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/document-b2b-sales/json` |
| OperationId | `ReportAPI_CreateDocumentB2BSalesJSONReport` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportRequest request = io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportRequest.builder()
        .date("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportResponse response = client.seller().financeAPIApi().createDocumentB2BSalesJSONReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 报表期为`YYYY-MM`. 报表可到2019年1月,包括 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 互联结报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/mutual-settlement` |
| OperationId | `ReportAPI_CreateMutualSettlementReport` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1CreateMutualSettlementReportRequest request = io.github.syttz.ozon4j.model.financeapi.V1CreateMutualSettlementReportRequest.builder()
        .date("示例值")
        .language(CommonLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse response = client.seller().financeAPIApi().createMutualSettlementReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1CreateMutualSettlementReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 报表期为`YYYY-MM`. |
| `language` | `language` | io.github.syttz.ozon4j.model.financeapi.CommonLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 购买的商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/products/buyout` |
| OperationId | `GetFinanceProductsBuyout` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutRequest request = io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutResponse response = client.seller().financeAPIApi().getFinanceProductsBuyout(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 报表的数据的日期. |
| `date_to` | `date_to` | String | 是 | 报表的日期. 最长时间为31天. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 赔偿报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/compensation` |
| OperationId | `ReportAPI_GetCompensationReport` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1GetCompensationReportRequest request = io.github.syttz.ozon4j.model.financeapi.V1GetCompensationReportRequest.builder()
        .date("示例值")
        .language(CompensationReportLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.CreateReportResponse response = client.seller().financeAPIApi().getCompensationReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1GetCompensationReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 报表期为`YYYY-MM`. |
| `language` | `language` | io.github.syttz.ozon4j.model.financeapi.CompensationReportLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.CreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 退款报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/decompensation` |
| OperationId | `ReportAPI_GetDecompensationReport` |
| 服务 | `FinanceAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.financeapi.V1GetDecompensationReportRequest request = io.github.syttz.ozon4j.model.financeapi.V1GetDecompensationReportRequest.builder()
        .date("示例值")
        .language(CompensationReportLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.financeapi.CreateReportResponse response = client.seller().financeAPIApi().getDecompensationReport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.financeapi.V1GetDecompensationReportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | String | 是 | 报表期为`YYYY-MM`. |
| `language` | `language` | io.github.syttz.ozon4j.model.financeapi.CompensationReportLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.financeapi.CreateReportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

