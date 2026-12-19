# FBOTransport（FBO 运输货位）

> FBO 运输货位：该服务共 **11** 个接口。
> Java 访问器：`client.seller().fboTransportApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/cargoes/transport/activate`](#关闭或启动输送中的运输货物座位) | 关闭或启动输送中的运输货物座位 |
| `POST` | [`/v1/cargoes/transport/activate/status`](#获得交通运输货物位置的启动或关闭状态) | 获得交通运输货物位置的启动或关闭状态 |
| `POST` | [`/v1/cargoes/transport/create`](#建立交通运输货物站) | 建立交通运输货物站 |
| `POST` | [`/v1/cargoes/transport/create/status`](#获得交通运输货物站的建立地位) | 获得交通运输货物站的建立地位 |
| `POST` | [`/v1/cargoes/transport/bind`](#连接或脱的货物座位和运输货物座位) | 连接或脱的货物座位和运输货物座位 |
| `POST` | [`/v1/cargoes/transport/bind/status`](#获得连接或脱的货物位置和交通货物位置的地位) | 获得连接或脱的货物位置和交通货物位置的地位 |
| `POST` | [`/v1/cargoes/supplies/get`](#获取有关供应中的货物位置的信息) | 获取有关供应中的货物位置的信息 |
| `POST` | [`/v1/cargoes/label/transport-by-order/create`](#生成出货标识符的运输货物位置标签) | 生成出货标识符的运输货物位置标签 |
| `POST` | [`/v1/cargoes/label/transport-by-order/status`](#获得交付标识符的交通货物标签生成状态) | 获得交付标识符的交通货物标签生成状态 |
| `POST` | [`/v1/cargoes/label/transport/create`](#根据货物位置标识符生成运输货物位置标签) | 根据货物位置标识符生成运输货物位置标签 |
| `POST` | [`/v1/cargoes/label/transport/status`](#获得货物位置标识符的运输货物位置标签生成状态) | 获得货物位置标识符的运输货物位置标签生成状态 |

---

## 关闭或启动输送中的运输货物座位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/activate` |
| OperationId | `CargoesTransportActivate` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateRequest.builder()
        .is_transport(true)
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateResponse response = client.seller().fboTransportApi().cargoesTransportActivate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `is_transport` | `is_transport` | Boolean | 是 | 要加入交通负载座位，请传 `true` |
| `supply_id` | `supply_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得交通运输货物位置的启动或关闭状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/activate/status` |
| OperationId | `CargoesTransportActivateStatus` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusResponse response = client.seller().fboTransportApi().cargoesTransportActivateStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 运行标识符是从 [/v1/cargoes/transport/activate](#operation/CargoesTransportActivate) 方法中使用的. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 建立交通运输货物站

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/create` |
| OperationId | `CargoesTransportCreate` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequest.builder()
        .supply_id(123L)
        .transport_cargoes(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateResponse response = client.seller().fboTransportApi().cargoesTransportCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |
| `transport_cargoes` | `transport_cargoes` | List<io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequestTransportCargoes> | 是 | 按类型的运输货物排行量 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得交通运输货物站的建立地位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/create/status` |
| OperationId | `CargoesTransportCreateStatus` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusResponse response = client.seller().fboTransportApi().cargoesTransportCreateStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String |  | 运行标识符是从 [/v1/cargoes/transport/create](#operation/CargoesTransportCreate) 方法中使用的. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 连接或脱的货物座位和运输货物座位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/bind` |
| OperationId | `CargoesTransportBind` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequest.builder()
        .cargoes_unbind_transport_cargoes(List.of())
        .supply_id(123L)
        .transport_cargo_bind(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindResponse response = client.seller().fboTransportApi().cargoesTransportBind(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargoes_unbind_transport_cargoes` | `cargoes_unbind_transport_cargoes` | List<Long> |  | 需要解锁的货物位置标识符. |
| `supply_id` | `supply_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |
| `transport_cargo_bind` | `transport_cargo_bind` | List<io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequestTransportCargoBind> |  | 需要连接的货物位置和运输货物位置的识别符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得连接或脱的货物位置和交通货物位置的地位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/transport/bind/status` |
| OperationId | `CargoesTransportBindStatus` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusResponse response = client.seller().fboTransportApi().cargoesTransportBindStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 运营标识符是从 [/v1/cargoes/transport/bind](#operation/CargoesTransportBind) 方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关供应中的货物位置的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/supplies/get` |
| OperationId | `CargoesSuppliesGet` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetRequest.builder()
        .supply_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetResponse response = client.seller().fboTransportApi().cargoesSuppliesGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_ids` | `supply_ids` | List<Long> | 是 | 供应标识符的列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 生成出货标识符的运输货物位置标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/label/transport-by-order/create` |
| OperationId | `CargoesLabelTransportByOrderCreate` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateRequest.builder()
        .order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateResponse response = client.seller().fboTransportApi().cargoesLabelTransportByOrderCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_id` | `order_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得交付标识符的交通货物标签生成状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/label/transport-by-order/status` |
| OperationId | `CargoesLabelTransportByOrderStatus` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusResponse response = client.seller().fboTransportApi().cargoesLabelTransportByOrderStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 运行标识符是从 [/v1/cargoes/label/transport-by-order/create](#operation/CargoesLabelTransportByOrderCreate) 的方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 根据货物位置标识符生成运输货物位置标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/label/transport/create` |
| OperationId | `CargoesLabelTransportCreate` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateRequest.builder()
        .supply_id(123L)
        .transport_cargo_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateResponse response = client.seller().fboTransportApi().cargoesLabelTransportCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |
| `transport_cargo_ids` | `transport_cargo_ids` | List<Long> |  | 如果没有传递任何信息,将会对所有运输货物的标签负责. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得货物位置标识符的运输货物位置标签生成状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/label/transport/status` |
| OperationId | `CargoesLabelTransportStatus` |
| 服务 | `FBOTransport` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusRequest request = io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusResponse response = client.seller().fboTransportApi().cargoesLabelTransportStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String |  | 运行标识符是从 [/v1/cargoes/label/transport/create](#operation/CargoesLabelTransportCreate) 的方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

