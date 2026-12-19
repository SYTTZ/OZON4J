# DeliveryAPI（配送方法）

> 配送方法：该服务共 **5** 个接口。
> Java 访问器：`client.seller().deliveryAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/delivery/check`](#检查买方可供交付的情况) | 检查买方可供交付的情况 |
| `POST` | [`/v2/delivery/checkout`](#获取可用的运输方式) | 获取可用的运输方式 |
| `POST` | [`/v1/delivery/map`](#删除地图上的点) | 删除地图上的点 |
| `POST` | [`/v1/delivery/point/info`](#获取自带点信息) | 获取自带点信息 |
| `POST` | [`/v1/delivery/point/list`](#获取自带出口点列表) | 获取自带出口点列表 |

---

## 检查买方可供交付的情况

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery/check` |
| OperationId | `DeliveryCheck` |
| 服务 | `DeliveryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckRequest request = io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckRequest.builder()
        .client_phone("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckResponse response = client.seller().deliveryAPIApi().deliveryCheck(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `client_phone` | `client_phone` | String | 是 | 买家的电话号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取可用的运输方式

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/delivery/checkout` |
| OperationId | `DeliveryCheckout` |
| 服务 | `DeliveryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest request = io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest.builder()
        .buyer_phone("示例值")
        .delivery_schema(V2DeliveryCheckoutRequestV2DeliverySchemaEnum.builder().build())
        .delivery_type(V1DeliveryCheckoutRequestDeliveryType.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse response = client.seller().deliveryAPIApi().deliveryCheckout(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `buyer_phone` | `buyer_phone` | String |  | 买家的电话号码. |
| `delivery_schema` | `delivery_schema` | io.github.syttz.ozon4j.model.deliveryapi.V2DeliveryCheckoutRequestV2DeliverySchemaEnum |  |  |
| `delivery_type` | `delivery_type` | io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequestDeliveryType |  |  |
| `items` | `items` | List<io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequestItem> |  | 商品信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除地图上的点

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery/map` |
| OperationId | `DeliveryMap` |
| 服务 | `DeliveryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequest request = io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequest.builder()
        .viewport(V1DeliveryMapRequestViewport.builder().build())
        .zoom(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapResponse response = client.seller().deliveryAPIApi().deliveryMap(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `viewport` | `viewport` | io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequestViewport |  |  |
| `zoom` | `zoom` | Integer |  | 图的规模. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取自带点信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery/point/info` |
| OperationId | `DeliveryPointInfo` |
| 服务 | `DeliveryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest request = io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest.builder()
        .map_point_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse response = client.seller().deliveryAPIApi().deliveryPointInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `map_point_ids` | `map_point_ids` | List<Long> |  | 它们是地图上的点标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取自带出口点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery/point/list` |
| OperationId | `DeliveryAPI_DeliveryPointList` |
| 服务 | `DeliveryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListResponse response = client.seller().deliveryAPIApi().deliveryPointList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

