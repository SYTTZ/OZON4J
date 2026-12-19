# SupplyOrderAPI（FBO 供货单与单据）

> FBO 供货单与单据：该服务共 **4** 个接口。
> Java 访问器：`client.seller().supplyOrderAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/supply-order/act/summary/get`](#获取有关文件的信息) | 获取有关文件的信息 |
| `POST` | [`/v1/supply-order/act/product/get`](#在文件中获取有关商品的信息) | 在文件中获取有关商品的信息 |
| `POST` | [`/v1/supply-order/act/accept`](#同意一个行为) | 同意一个行为 |
| `POST` | [`/v1/supply-order/act/accept/status`](#获得协议状态) | 获得协议状态 |

---

## 获取有关文件的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/act/summary/get` |
| OperationId | `SupplyOrderActSummaryGet` |
| 服务 | `SupplyOrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetRequest request = io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetRequest.builder()
        .order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetResponse response = client.seller().supplyOrderAPIApi().supplyOrderActSummaryGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_id` | `order_id` | Long | 是 | 通过 [/v3/supply-order/list] (#operation/SupplyOrderList) 方式的供应申请标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 在文件中获取有关商品的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/act/product/get` |
| OperationId | `SupplyOrderActProductGet` |
| 服务 | `SupplyOrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetRequest request = io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetRequest.builder()
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetResponse response = client.seller().supplyOrderAPIApi().supplyOrderActProductGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | Long | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 同意一个行为

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/act/accept` |
| OperationId | `SupplyOrderActAccept` |
| 服务 | `SupplyOrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptRequest request = io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptRequest.builder()
        .act_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptResponse response = client.seller().supplyOrderAPIApi().supplyOrderActAccept(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `act_id` | `act_id` | Long | 是 | 通过 [/v1/supply-order/act/summary/get] (#operation/SupplyOrderActSummaryGet) 或 [/v1/supply-order/act/product/get] (#op... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得协议状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/act/accept/status` |
| OperationId | `SupplyOrderActAcceptStatus` |
| 服务 | `SupplyOrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusRequest request = io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusResponse response = client.seller().supplyOrderAPIApi().supplyOrderActAcceptStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符来自 [/v1/supply-order/act/accept](#operation/SupplyOrderActAccept). |

### 响应

返回类型：`io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

