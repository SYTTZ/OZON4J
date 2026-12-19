# Receipt（收据）

> 收据：该服务共 **3** 个接口。
> Java 访问器：`client.seller().receiptApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/receipts/get`](#获取pdf格式的支票) | 获取PDF格式的支票 |
| `POST` | [`/v1/receipts/seller/list`](#获取卖家的支票列表) | 获取卖家的支票列表 |
| `POST` | [`/v1/receipts/upload`](#查询中) | 查询中 |

---

## 获取PDF格式的支票

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/receipts/get` |
| OperationId | `GetReceipt` |
| 服务 | `Receipt` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.receipt.V1GetReceiptRequest request = io.github.syttz.ozon4j.model.receipt.V1GetReceiptRequest.builder()
        .receipt_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.receipt.V1GetReceiptResponse response = client.seller().receiptApi().getReceipt(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.receipt.V1GetReceiptRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `receipt_id` | `receipt_id` | String | 是 | 查克标识符. 通过 [/v1/receipts/seller/list]#operation/ReceiptsSellerList来获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.receipt.V1GetReceiptResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取卖家的支票列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/receipts/seller/list` |
| OperationId | `ReceiptsSellerList` |
| 服务 | `Receipt` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListRequest request = io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListRequest.builder()
        .page(123L)
        .page_size(123L)
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListResponse response = client.seller().receiptApi().receiptsSellerList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Long |  | 需要错过的页面数量. |
| `page_size` | `page_size` | Long |  | 页面上的元素数量. |
| `posting_numbers` | `posting_numbers` | List<String> |  | 通过发送号码来过. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 查询中

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/receipts/upload` |
| OperationId | `UploadReceipt` |
| 服务 | `Receipt` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.receipt.V1UploadReceiptRequest request = io.github.syttz.ozon4j.model.receipt.V1UploadReceiptRequest.builder()
        .content("示例值")
        .operation_type("示例值")
        .parent_receipt_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.receipt.V1UploadReceiptResponse response = client.seller().receiptApi().uploadReceipt(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.receipt.V1UploadReceiptRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `content` | `content` | byte[] | 是 | 文件内容是二进制的. |
| `operation_type` | `operation_type` | String | 是 | 运算类型. 通过 [/v1/receipts/seller/list]#operation/ReceiptsSellerList来获取参数值. |
| `parent_receipt_id` | `parent_receipt_id` | String |  | 给我一个代币的标识符,给我一个代币的标识符, |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 发货号码. |
| `receipt_number` | `receipt_number` | String | 是 | 这是一个支票号码. |
| `type` | `type` | io.github.syttz.ozon4j.model.receipt.V1UploadReceiptRequestTypeEnum | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.receipt.V1UploadReceiptResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

