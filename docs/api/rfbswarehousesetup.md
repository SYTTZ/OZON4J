# rFBSWarehouseSetup（rFBS Express 仓库设置）

> rFBS Express 仓库设置：该服务共 **7** 个接口。
> Java 访问器：`client.seller().rfbsWarehouseSetupApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/warehouse/erfbs/aggregator/create`](#建立一个配送方式的仓库-ozon合作伙伴) | 建立一个配送方式的仓库 Ozon合作伙伴 |
| `POST` | [`/v1/warehouse/erfbs/update`](#更新仓库) | 更新仓库 |
| `POST` | [`/v1/warehouse/erfbs/aggregator/delivery-method/update`](#更新送货方式-ozon合作伙伴) | 更新送货方式 Ozon合作伙伴 |
| `POST` | [`/v1/warehouse/erfbs/non-integrated/create`](#建立一个交货方式的仓库-你或第三方服务) | 建立一个交货方式的仓库 你或第三方服务 |
| `POST` | [`/v1/warehouse/erfbs/non-integrated/delivery-method/update`](#更新送货方式-您或第三方服务) | 更新送货方式 您或第三方服务 |
| `POST` | [`/v1/warehouse/rfbs/pause`](#暂停-rfbs存储器) | 暂停 rFBS存储器 |
| `POST` | [`/v1/warehouse/rfbs/unpause`](#暂停-rfbs-存储器) | 暂停 rFBS 存储器 |

---

## 建立一个配送方式的仓库 Ozon合作伙伴

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/erfbs/aggregator/create` |
| OperationId | `WarehouseERFBSAggregatorCreate` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequest request = io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequest.builder()
        .address_coordinates(V1WarehouseERFBSAggregatorCreateRequestAddressCoordinates.builder().build())
        .is_auto_assembly(true)
        .delivery_method(V1WarehouseERFBSAggregatorCreateRequestDeliveryMethod.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse response = client.seller().rfbsWarehouseSetupApi().warehouseERFBSAggregatorCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `address_coordinates` | `address_coordinates` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequestAddressCoordinates | 是 |  |
| `is_auto_assembly` | `is_auto_assembly` | Boolean |  | 如果车库上可用，则为 `true` |
| `delivery_method` | `delivery_method` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequestDeliveryMethod | 是 |  |
| `min_order_value` | `min_order_value` | Long |  | 订单的最低价格. |
| `name` | `name` | String | 是 | 仓库名称. |
| `phone` | `phone` | String | 是 | 库存电话号码. |
| `timetable_warehouse` | `timetable_warehouse` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequestTimetableWarehouse | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新仓库

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/erfbs/update` |
| OperationId | `WarehouseERFBSUpdate` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequest request = io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequest.builder()
        .is_auto_assembly(true)
        .min_order_value(123L)
        .name("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse response = client.seller().rfbsWarehouseSetupApi().warehouseERFBSUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `is_auto_assembly` | `is_auto_assembly` | Boolean |  | 如果车库上可用，则为 `true` |
| `min_order_value` | `min_order_value` | Long |  | 订单的最低价格. |
| `name` | `name` | String |  | 仓库名称. |
| `phone` | `phone` | String |  | 库存电话号码. |
| `timetable_warehouse` | `timetable_warehouse` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequestTimetableWarehouse |  |  |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新送货方式 Ozon合作伙伴

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/erfbs/aggregator/delivery-method/update` |
| OperationId | `WarehouseERFBSAggregatorDeliveryMethodUpdate` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest request = io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest.builder()
        .courier_comment("示例值")
        .is_courier_phone_same_as_warehouse(true)
        .courier_phones(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse response = client.seller().rfbsWarehouseSetupApi().warehouseERFBSAggregatorDeliveryMethodUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `courier_comment` | `courier_comment` | String |  | 给快递员留言. |
| `is_courier_phone_same_as_warehouse` | `is_courier_phone_same_as_warehouse` | Boolean |  | 如果如果是`is_courier_phone_same_as_warehouse = true`,当前的电话号码将显示在`courier_phones`，则为 `true` |
| `courier_phones` | `courier_phones` | List<String> |  | 电话号码是为了联系快递员. |
| `cut_in` | `cut_in` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestCutin |  | 时间要组装. |
| `deliver_to_pvz` | `deliver_to_pvz` | Boolean |  | 如果送送Ozon Express到Ozon交付点，则为 `true` |
| `delivery_costs` | `delivery_costs` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestDeliveryCosts |  |  |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `name` | `name` | String |  | 交货方式的名称. |
| `return_settings` | `return_settings` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequestReturnSettings |  |  |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 建立一个交货方式的仓库 你或第三方服务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/erfbs/non-integrated/create` |
| OperationId | `WarehouseERFBSNonIntegratedCreate` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequest request = io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequest.builder()
        .address_coordinates(V1WarehouseERFBSNonIntegratedCreateRequestAddressCoordinates.builder().build())
        .is_auto_assembly(true)
        .delivery_method(V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethod.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse response = client.seller().rfbsWarehouseSetupApi().warehouseERFBSNonIntegratedCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `address_coordinates` | `address_coordinates` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequestAddressCoordinates | 是 |  |
| `is_auto_assembly` | `is_auto_assembly` | Boolean |  | 如果车库上可用，则为 `true` |
| `delivery_method` | `delivery_method` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethod | 是 |  |
| `min_order_value` | `min_order_value` | Long |  | 订单的最低价格是卢布. |
| `name` | `name` | String | 是 | 仓库名称. |
| `phone` | `phone` | String | 是 | 库存电话号码. |
| `timetable_warehouse` | `timetable_warehouse` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequestTimetableWarehouse | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新送货方式 您或第三方服务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/erfbs/non-integrated/delivery-method/update` |
| OperationId | `WarehouseERFBSNonIntegratedDeliveryMethodUpdate` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest request = io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest.builder()
        .courier_cutoff(V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff.N5)
        .cut_in(V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCutin.N15)
        .delivery_method_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse response = client.seller().rfbsWarehouseSetupApi().warehouseERFBSNonIntegratedDeliveryMethodUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `courier_cutoff` | `courier_cutoff` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff | 是 | 运输速度. |
| `cut_in` | `cut_in` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCutin | 是 | 时间要组装. |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `name` | `name` | String | 是 | 交货方式的名称. |
| `return_settings` | `return_settings` | io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettings | 是 |  |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 暂停 rFBS存储器

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/rfbs/pause` |
| OperationId | `WarehouseRfbsPause` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseRequest request = io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse response = client.seller().rfbsWarehouseSetupApi().warehouseRfbsPause(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long |  | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 暂停 rFBS 存储器

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/rfbs/unpause` |
| OperationId | `WarehouseRfbsUnpause` |
| 服务 | `rFBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseRequest request = io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse response = client.seller().rfbsWarehouseSetupApi().warehouseRfbsUnpause(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long |  | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

