# OrderPickupFBP（FBP Pick-up 订单）

> FBP Pick-up 订单：该服务共 **2** 个接口。
> Java 访问器：`client.seller().orderPickupFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/order/pick-up/cancel`](#取消接送) | 取消接送 |
| `POST` | [`/v1/fbp/order/pick-up/dlv/edit`](#修改关口数据) | 修改关口数据 |

---

## 取消接送

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/pick-up/cancel` |
| OperationId | `FbpAPI_FbpOrderPickUpCancel` |
| 服务 | `OrderPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest request = io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse response = client.seller().orderPickupFBPApi().fbpOrderPickUpCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 修改关口数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/pick-up/dlv/edit` |
| OperationId | `FbpAPI_FbpOrderPickUpDlvEdit` |
| 服务 | `OrderPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest request = io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest.builder()
        .pickup_details(V1FbpOrderPickUpDlvEditRequestPickUpDetails.builder().build())
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse response = client.seller().orderPickupFBPApi().fbpOrderPickUpDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `pickup_details` | `pickup_details` | io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequestPickUpDetails | 是 |  |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

