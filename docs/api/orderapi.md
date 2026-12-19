# OrderAPI（订单）

> 订单：该服务共 **5** 个接口。
> Java 访问器：`client.seller().orderAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/order/cancel`](#取消订单) | 取消订单 |
| `POST` | [`/v1/order/cancel/check`](#检查取消订单的可能性) | 检查取消订单的可能性 |
| `POST` | [`/v1/order/cancel/status`](#获取取取消订单的状态) | 获取取取消订单的状态 |
| `POST` | [`/v2/order/create`](#创建订单) | 创建订单 |
| `POST` | [`/v1/order/code/get`](#获取订单发行代码) | 获取订单发行代码 |

---

## 取消订单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/order/cancel` |
| OperationId | `OrderAPI_OrderCancel` |
| 服务 | `OrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelRequest request = io.github.syttz.ozon4j.model.orderapi.V1OrderCancelRequest.builder()
        .order_number("示例值")
        .reason_id(123L)
        .reason_message("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelResponse response = client.seller().orderAPIApi().orderCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_number` | `order_number` | String | 是 | 订单号码. |
| `reason_id` | `reason_id` | Integer | 是 | 取消订单的原因的标识. |
| `reason_message` | `reason_message` | String |  | 取消订单的原因. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查取消订单的可能性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/order/cancel/check` |
| OperationId | `OrderAPI_OrderCancelCheck` |
| 服务 | `OrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckRequest request = io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckRequest.builder()
        .order_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckResponse response = client.seller().orderAPIApi().orderCancelCheck(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_number` | `order_number` | String | 是 | 订单号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取取取消订单的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/order/cancel/status` |
| OperationId | `OrderAPI_OrderCancelStatus` |
| 服务 | `OrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusRequest request = io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusRequest.builder()
        .order_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusResponse response = client.seller().orderAPIApi().orderCancelStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_number` | `order_number` | String | 是 | 订单号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建订单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/order/create` |
| OperationId | `OrderAPI_OrderCreate` |
| 服务 | `OrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderapi.V1OrderCreateRequest request = io.github.syttz.ozon4j.model.orderapi.V1OrderCreateRequest.builder()
        .buyer(OrderCreateRequestBuyer.builder().build())
        .delivery(OrderCreateRequestDelivery.builder().build())
        .delivery_schema(OrderCreateRequestV2DeliverySchemaEnum.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderapi.V1OrderCreateResponse response = client.seller().orderAPIApi().orderCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderapi.V1OrderCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `buyer` | `buyer` | io.github.syttz.ozon4j.model.orderapi.OrderCreateRequestBuyer | 是 |  |
| `delivery` | `delivery` | io.github.syttz.ozon4j.model.orderapi.OrderCreateRequestDelivery | 是 |  |
| `delivery_schema` | `delivery_schema` | io.github.syttz.ozon4j.model.orderapi.OrderCreateRequestV2DeliverySchemaEnum | 是 |  |
| `recipient` | `recipient` | io.github.syttz.ozon4j.model.orderapi.OrderCreateRequestRecipient | 是 |  |
| `splits` | `splits` | List<io.github.syttz.ozon4j.model.orderapi.OrderCreateRequestSplit> | 是 | 关于货物信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderapi.V1OrderCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取订单发行代码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/order/code/get` |
| OperationId | `OrderAPI_OrderCodeGet` |
| 服务 | `OrderAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest request = io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest.builder()
        .order_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse response = client.seller().orderAPIApi().orderCodeGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_number` | `order_number` | String | 是 | 订单号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

