# OrderDirectFBP（FBP 直发订单）

> FBP 直发订单：该服务共 **5** 个接口。
> Java 访问器：`client.seller().orderDirectFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/order/direct/cancel`](#取消输送) | 取消输送 |
| `POST` | [`/v1/fbp/order/direct/seller-dlv/edit`](#更新卖家的力量的交付信息) | 更新卖家的力量的交付信息 |
| `POST` | [`/v1/fbp/order/direct/tpl-dlv/edit`](#更新第三方交通公司的运输信息) | 更新第三方交通公司的运输信息 |
| `POST` | [`/v1/fbp/order/direct/timeslot/edit`](#在交付申请中删除时段) | 在交付申请中删除时段 |
| `POST` | [`/v1/fbp/order/direct/timeslot/list`](#获取时间段列表) | 获取时间段列表 |

---

## 取消输送

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/direct/cancel` |
| OperationId | `FbpAPI_FbpOrderDirectCancel` |
| 服务 | `OrderDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelRequest request = io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelResponse response = client.seller().orderDirectFBPApi().fbpOrderDirectCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新卖家的力量的交付信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/direct/seller-dlv/edit` |
| OperationId | `FbpAPI_FbpOrderDirectSellerDlvEdit` |
| 服务 | `OrderDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditRequest request = io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditRequest.builder()
        .driver_name("示例值")
        .row_version(123L)
        .supply_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditResponse response = client.seller().orderDirectFBPApi().fbpOrderDirectSellerDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `driver_name` | `driver_name` | String | 是 | 车手的身份. |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |
| `vehicle_number` | `vehicle_number` | String | 是 | 这是车号. |
| `vehicle_type` | `vehicle_type` | String | 是 | 这是一辆车型. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新第三方交通公司的运输信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/direct/tpl-dlv/edit` |
| OperationId | `FbpOrderDirectTplDlvEdit` |
| 服务 | `OrderDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditRequest request = io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .tracking_number("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditResponse response = client.seller().orderDirectFBPApi().fbpOrderDirectTplDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |
| `tracking_number` | `tracking_number` | String | 是 | 发货单号. |
| `transport_company_name` | `transport_company_name` | String | 是 | 交通公司的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 在交付申请中删除时段

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/direct/timeslot/edit` |
| OperationId | `FbpAPI_FbpEditTimeslot` |
| 服务 | `OrderDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotRequest request = io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .timeslot_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotResponse response = client.seller().orderDirectFBPApi().fbpEditTimeslot(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |
| `timeslot_start` | `timeslot_start` | OffsetDateTime | 是 | 时间段开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取时间段列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/direct/timeslot/list` |
| OperationId | `FbpAPI_FbpAvailableTimeslotList` |
| 服务 | `OrderDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListRequest request = io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListRequest.builder()
        .interval_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .interval_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListResponse response = client.seller().orderDirectFBPApi().fbpAvailableTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `interval_end` | `interval_end` | OffsetDateTime | 是 | 时间段的时间段的结束日期. |
| `interval_start` | `interval_start` | OffsetDateTime | 是 | 时间段的开始日期. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

