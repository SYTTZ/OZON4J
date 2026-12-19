# WarehouseAPI（FBS / rFBS 仓库）

> FBS / rFBS 仓库：该服务共 **10** 个接口。
> Java 访问器：`client.seller().warehouseAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/warehouse/list`](#仓库列表) | 仓库列表 |
| `POST` | [`/v1/delivery-method/list`](#仓库运送方法列表) | 仓库运送方法列表 |
| `POST` | [`/v2/delivery-method/list`](#realfbs仓库的交付方式列表) | realFBS仓库的交付方式列表 |
| `POST` | [`/v1/delivery-method/return/settings/get`](#获取-rfbs-和-rfbs-express-返回设置信息) | 获取 rFBS 和 rFBS Express 返回设置信息 |
| `POST` | [`/v2/warehouse/list`](#仓库列表) | 仓库列表 |
| `POST` | [`/v1/warehouse/operation/status`](#获取操作状态) | 获取操作状态 |
| `POST` | [`/v1/warehouse/archive`](#将仓库转移到档案库) | 将仓库转移到档案库 |
| `POST` | [`/v1/warehouse/unarchive`](#将仓库从档案中移动) | 将仓库从档案中移动 |
| `POST` | [`/v1/warehouse/invalid-products/get`](#获取货物出货限制的清单) | 获取货物出货限制的清单 |
| `POST` | [`/v1/warehouse/warehouses-with-invalid-products`](#获取货物运输有限的仓仓库名称单) | 获取货物运输有限的仓仓库名称单 |

---

## 仓库列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/list` |
| OperationId | `WarehouseAPI_WarehouseList` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseListRequest request = io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseListRequest.builder()
        .limit(123L)
        .offset(123L)
        .with(V1WarehouseListRequestWith.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.WarehouseWarehouseListResponse response = client.seller().warehouseAPIApi().warehouseList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `with` | `with` | io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseListRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.WarehouseWarehouseListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 仓库运送方法列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery-method/list` |
| OperationId | `WarehouseAPI_DeliveryMethodList` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListRequest request = io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListRequest.builder()
        .filter(DeliveryMethodListRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListResponse response = client.seller().warehouseAPIApi().deliveryMethodList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.warehouseapi.DeliveryMethodListRequestFilter |  |  |
| `limit` | `limit` | Long | 是 | 答案中的元素数量. 最多是50,最少是1. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## realFBS仓库的交付方式列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/delivery-method/list` |
| OperationId | `WarehouseAPI_DeliveryMethodListV2` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request request = io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request.builder()
        .cursor("示例值")
        .filter(DeliveryMethodListV2RequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Response response = client.seller().warehouseAPIApi().deliveryMethodListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.warehouseapi.DeliveryMethodListV2RequestFilter |  |  |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.warehouseapi.DeliveryMethodListV2RequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取 rFBS 和 rFBS Express 返回设置信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/delivery-method/return/settings/get` |
| OperationId | `GetDeliveryMethodReturnSettingsV1` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Request request = io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Request.builder()
        .delivery_method_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Response response = client.seller().warehouseAPIApi().getDeliveryMethodReturnSettingsV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 输送方式标识符. 通过 [/v2/delivery-method/list]#operation/WarehouseAPI_DeliveryMethodListV2获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 仓库列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/warehouse/list` |
| OperationId | `WarehouseListV2` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Request request = io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Request.builder()
        .limit(123L)
        .cursor("示例值")
        .warehouse_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Response response = client.seller().warehouseAPIApi().warehouseListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `warehouse_ids` | `warehouse_ids` | List<Long> |  | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取操作状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/operation/status` |
| OperationId | `GetWarehouseFBSOperationStatus` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusRequest request = io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusResponse response = client.seller().warehouseAPIApi().getWarehouseFBSOperationStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将仓库转移到档案库

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/archive` |
| OperationId | `ArchiveWarehouseFBS` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSRequest request = io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSRequest.builder()
        .reason("示例值")
        .return_point_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSResponse response = client.seller().warehouseAPIApi().archiveWarehouseFBS(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `reason` | `reason` | String | 是 | 搬到档案馆的原因. |
| `return_point_id` | `return_point_id` | Long |  | 返回点标识符. 通过 [/v1/warehouse/fbs/update/return-point/list]#operation/WarehouseFBSUpdateReturnPointList获取参数值. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将仓库从档案中移动

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/unarchive` |
| OperationId | `UnarchiveWarehouseFBS` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSRequest request = io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSRequest.builder()
        .return_point_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSResponse response = client.seller().warehouseAPIApi().unarchiveWarehouseFBS(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `return_point_id` | `return_point_id` | Long |  | 返回点标识符. 通过 [/v1/warehouse/fbs/update/return-point/list]#operation/WarehouseFBSUpdateReturnPointList获取参数值. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取货物出货限制的清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/invalid-products/get` |
| OperationId | `WarehouseInvalidProductsGet` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetRequest request = io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetRequest.builder()
        .last_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetResponse response = client.seller().warehouseAPIApi().warehouseInvalidProductsGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | Long |  | 页面上最后值的识别符. 在第一个查询时,请空置这个字段. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. 通过 [/v1/warehouse/warehouses-with-invalid-products]#operation/WarehouseWithInvalidProducts来获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取货物运输有限的仓仓库名称单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/warehouses-with-invalid-products` |
| OperationId | `WarehouseWithInvalidProducts` |
| 服务 | `WarehouseAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseWithInvalidProductsResponse response = client.seller().warehouseAPIApi().warehouseWithInvalidProducts();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseWithInvalidProductsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

