# OrderDropOffFBP（FBP Drop-off 订单）

> FBP Drop-off 订单：该服务共 **3** 个接口。
> Java 访问器：`client.seller().orderDropOffFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/order/drop-off/cancel`](#取消下载) | 取消下载 |
| `POST` | [`/v1/fbp/order/drop-off/dlv/edit`](#转换到下降点的输送信息) | 转换到下降点的输送信息 |
| `POST` | [`/v1/fbp/order/drop-off/timetable`](#获取一个点的下降工作时间表) | 获取一个点的下降工作时间表 |

---

## 取消下载

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/drop-off/cancel` |
| OperationId | `FbpAPI_FbpOrderDropOffCancel` |
| 服务 | `OrderDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest request = io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse response = client.seller().orderDropOffFBPApi().fbpOrderDropOffCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 转换到下降点的输送信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/drop-off/dlv/edit` |
| OperationId | `FbpAPI_FbpOrderDropOffDlvEdit` |
| 服务 | `OrderDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest request = io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest.builder()
        .drop_off_date("示例值")
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse response = client.seller().orderDropOffFBPApi().fbpOrderDropOffDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_date` | `drop_off_date` | String | 是 | 交货到达的日期. |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取一个点的下降工作时间表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/drop-off/timetable` |
| OperationId | `FbpAPI_FbpOrderDropOffTimetable` |
| 服务 | `OrderDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest request = io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest.builder()
        .drop_off_point_id(123L)
        .province_uuid("示例值")
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse response = client.seller().orderDropOffFBPApi().fbpOrderDropOffTimetable(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_point_id` | `drop_off_point_id` | Long | 是 | 停机点的标识符. |
| `province_uuid` | `province_uuid` | String | 是 | 唯一的省份标识符. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

