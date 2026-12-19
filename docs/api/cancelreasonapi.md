# CancelReasonAPI（取消原因）

> 取消原因：该服务共 **3** 个接口。
> Java 访问器：`client.seller().cancelReasonAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/cancel-reason/list`](#取消发送的原因) | 取消发送的原因 |
| `POST` | [`/v1/cancel-reason/list-by-order`](#订单取消的原因) | 订单取消的原因 |
| `POST` | [`/v1/cancel-reason/list-by-posting`](#取消发送的原因) | 取消发送的原因 |

---

## 取消发送的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cancel-reason/list` |
| OperationId | `CancelReasonList` |
| 服务 | `CancelReasonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListResponse response = client.seller().cancelReasonAPIApi().cancelReasonList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 订单取消的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cancel-reason/list-by-order` |
| OperationId | `CancelReasonListByOrder` |
| 服务 | `CancelReasonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderRequest request = io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderRequest.builder()
        .order_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderResponse response = client.seller().cancelReasonAPIApi().cancelReasonListByOrder(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_number` | `order_number` | String | 是 | 订单号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 取消发送的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cancel-reason/list-by-posting` |
| OperationId | `CancelReasonAPI_CancelReasonListByPosting` |
| 服务 | `CancelReasonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingRequest request = io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingResponse response = client.seller().cancelReasonAPIApi().cancelReasonListByPosting(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

