# SupplierAPI（供应商）

> 供应商：该服务共 **4** 个接口。
> Java 访问器：`client.seller().supplierAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/invoice/create-or-update`](#创建或更改账单) | 创建或更改账单 |
| `POST` | [`/v1/invoice/file/upload`](#查看账单) | 查看账单 |
| `POST` | [`/v2/invoice/get`](#获取账单信息) | 获取账单信息 |
| `POST` | [`/v1/invoice/delete`](#删除账单链接) | 删除账单链接 |

---

## 创建或更改账单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/invoice/create-or-update` |
| OperationId | `InvoiceAPI_InvoiceCreateOrUpdateV2` |
| 服务 | `SupplierAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Request request = io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Request.builder()
        .date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .hs_codes(List.of())
        .number("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response response = client.seller().supplierAPIApi().invoiceCreateOrUpdateV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | OffsetDateTime | 是 | 账单日期. |
| `hs_codes` | `hs_codes` | List<io.github.syttz.ozon4j.model.supplierapi.V2HsCode> |  | 商品的HS代码. |
| `number` | `number` | String |  | 账单号码. 号码可以包含字母和数字,最大长度是50个符号. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `price` | `price` | Double |  | 按账单的价值. 分分小部分的分数是点,在点之后的两个符号. |
| `price_currency` | `price_currency` | String |  | 账单的货币: - `USD` 美元, - `EUR` 欧元, - `TRY` 土耳其利拉, - `CNY` 元, - `RUB` 卢布, - `GBP` 英. 默认值  `USD`. |
| `url` | `url` | String | 是 | 链接到账单. 为了创建链接,使用 [v1/invoice/file/upload](#operation/invoice_upload) 方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 查看账单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/invoice/file/upload` |
| OperationId | `invoice_upload` |
| 服务 | `SupplierAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadRequest request = io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadRequest.builder()
        .base64_content("示例值")
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse response = client.seller().supplierAPIApi().upload(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `base64_content` | `base64_content` | String | 是 | 账单是Base64编码的. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取账单信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/invoice/get` |
| OperationId | `invoice_getV2` |
| 服务 | `SupplierAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplierapi.V1InvoiceGetRequest request = io.github.syttz.ozon4j.model.supplierapi.V1InvoiceGetRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplierapi.V2InvoiceGetV2Response response = client.seller().supplierAPIApi().getV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplierapi.V1InvoiceGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplierapi.V2InvoiceGetV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除账单链接

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/invoice/delete` |
| OperationId | `invoice_delete` |
| 服务 | `SupplierAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteRequest request = io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteResponse response = client.seller().supplierAPIApi().delete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

