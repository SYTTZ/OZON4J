# FBO（FBO 供货单）

> FBO 供货单：该服务共 **16** 个接口。
> Java 访问器：`client.seller().fboApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/posting/fbo/list`](#发送列表) | 发送列表 |
| `POST` | [`/v3/posting/fbo/list`](#获取发送列表) | 获取发送列表 |
| `POST` | [`/v2/posting/fbo/get`](#发送信息) | 发送信息 |
| `POST` | [`/v1/posting/fbo/cancel-reason/list`](#根据fbo方案取消发送的原因) | 根据FBO方案取消发送的原因 |
| `POST` | [`/v1/supply-order/status/counter`](#身份申请数量) | 身份申请数量 |
| `POST` | [`/v1/supply-order/bundle`](#供应或供应申请的组成) | 供应或供应申请的组成 |
| `POST` | [`/v3/supply-order/list`](#送到ozon仓库的申请列表) | 送到Ozon仓库的申请列表 |
| `POST` | [`/v3/supply-order/get`](#关于供应申请的信息) | 关于供应申请的信息 |
| `POST` | [`/v1/supply-order/timeslot/get`](#交付间隔) | 交付间隔 |
| `POST` | [`/v2/supply-order/timeslot/list`](#获取可用的交付间隔列表) | 获取可用的交付间隔列表 |
| `POST` | [`/v1/supply-order/timeslot/update`](#更新输送间隔) | 更新输送间隔 |
| `POST` | [`/v1/supply-order/timeslot/status`](#供应间隔状态) | 供应间隔状态 |
| `POST` | [`/v1/supply-order/pass/create`](#显示车手和车辆的数据) | 显示车手和车辆的数据 |
| `POST` | [`/v1/supply-order/pass/status`](#输入关于司机和汽车的数据状态) | 输入关于司机和汽车的数据状态 |
| `POST` | [`/v1/supply-order/details`](#获取有关供应申请的详细信息) | 获取有关供应申请的详细信息 |
| `GET` | [`/v1/supplier/available_warehouses`](#臭氧库的装载量) | 臭氧库的装载量 |

---

## 发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbo/list` |
| OperationId | `PostingAPI_GetFboPostingList` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingListRequest request = io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingListRequest.builder()
        .dir("示例值")
        .filter(PostingGetFboPostingListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V2FboPostingListResponse response = client.seller().fboApi().getFboPostingList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `dir` | `dir` | String |  | 排序方向: - 随着增长的`ASC`,随着减少的`DESC`. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多1000, - 最少1. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果`offset = 10`,答案将从第11个元素开始.最大值是20000. |
| `translit` | `translit` | Boolean |  | 如果已启用基里文中转换地址为拉丁文 `true`. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbo.PostingFboPostingWithParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V2FboPostingListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/fbo/list` |
| OperationId | `PostingFboList` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequest request = io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequest.builder()
        .cursor("示例值")
        .filter(Postingv3PostingFboListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListResponse response = client.seller().fboApi().postingFboList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequestSortDirEnum |  |  |
| `translit` | `translit` | Boolean |  | 要将地址从基里文中转换为拉丁文，请传 `true` |
| `with` | `with` | io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发送信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbo/get` |
| OperationId | `PostingAPI_GetFboPosting` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingRequest request = io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingRequest.builder()
        .posting_number("示例值")
        .translit(true)
        .with(PostingFboPostingWithParams.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V2FboPostingResponse response = client.seller().fboApi().getFboPosting(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `translit` | `translit` | Boolean |  | 如果已启用基里文中转换地址为拉丁文 `true`. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbo.PostingFboPostingWithParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V2FboPostingResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 根据FBO方案取消发送的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbo/cancel-reason/list` |
| OperationId | `PostingAPI_GetPostingFboCancelReasonList` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbo.V1CancelReasonListResponseFbo response = client.seller().fboApi().getPostingFboCancelReasonList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1CancelReasonListResponseFbo`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 身份申请数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/status/counter` |
| OperationId | `SupplyOrderAPI_SupplyOrderStatusCounter` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderStatusCounterResponse response = client.seller().fboApi().supplyOrderStatusCounter();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderStatusCounterResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 供应或供应申请的组成

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/bundle` |
| OperationId | `SupplyOrderBundle` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleRequest request = io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleRequest.builder()
        .bundle_ids(List.of())
        .is_asc(true)
        .item_tags_calculation(GetSupplyOrderBundleRequestItemTagsCalculation.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleResponse response = client.seller().fboApi().supplyOrderBundle(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_ids` | `bundle_ids` | List<String> | 是 | 供应物品组合的标识符. |
| `is_asc` | `is_asc` | Boolean |  | 要按增长排序，请传 `true` |
| `item_tags_calculation` | `item_tags_calculation` | io.github.syttz.ozon4j.model.fbo.GetSupplyOrderBundleRequestItemTagsCalculation |  |  |
| `last_id` | `last_id` | String |  | 在页面上,最后一个 SKU 值的标识符. |
| `limit` | `limit` | Integer | 是 | 页面上的商品数量. |
| `query` | `query` | String |  | 搜索请求,例如:按名称,文章或 SKU. |
| `sort_field` | `sort_field` | io.github.syttz.ozon4j.model.fbo.V1ItemSortField |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 送到Ozon仓库的申请列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/supply-order/list` |
| OperationId | `SupplyOrderList` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListRequest request = io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListRequest.builder()
        .filter(SupplyOrderListRequestFilter.builder().build())
        .last_id("示例值")
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListResponse response = client.seller().fboApi().supplyOrderList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbo.SupplyOrderListRequestFilter | 是 |  |
| `last_id` | `last_id` | String |  | 页面上最后值的识别符. 在第一个查询时,请空置这个字段. |
| `limit` | `limit` | Integer | 是 | 页面上的值数量. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.fbo.SupplyOrderListRequestSortByEnum | 是 |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.fbo.SupplyOrderListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 关于供应申请的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/supply-order/get` |
| OperationId | `SupplyOrderGet` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetRequest request = io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetRequest.builder()
        .order_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetResponse response = client.seller().fboApi().supplyOrderGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_ids` | `order_ids` | List<Long> | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 交付间隔

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/timeslot/get` |
| OperationId | `SupplyOrderAPI_GetSupplyOrderTimeslots` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsRequest request = io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsRequest.builder()
        .supply_order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsResponse response = client.seller().fboApi().getSupplyOrderTimeslots(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_order_id` | `supply_order_id` | Long | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取可用的交付间隔列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/supply-order/timeslot/list` |
| OperationId | `SupplyOrderTimeslotList` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListRequest request = io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListRequest.builder()
        .order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListResponse response = client.seller().fboApi().supplyOrderTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_id` | `order_id` | Long | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新输送间隔

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/timeslot/update` |
| OperationId | `SupplyOrderAPI_UpdateSupplyOrderTimeslot` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotRequest request = io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotRequest.builder()
        .supply_order_id(123L)
        .timeslot(V1SupplyOrderTimeslot.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotResponse response = client.seller().fboApi().updateSupplyOrderTimeslot(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_order_id` | `supply_order_id` | Long | 是 | 供应申请的标识符. |
| `timeslot` | `timeslot` | io.github.syttz.ozon4j.model.fbo.V1SupplyOrderTimeslot | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 供应间隔状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/timeslot/status` |
| OperationId | `SupplyOrderAPI_GetSupplyOrderTimeslotStatus` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusRequest request = io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusResponse response = client.seller().fboApi().getSupplyOrderTimeslotStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 显示车手和车辆的数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/pass/create` |
| OperationId | `SupplyOrderAPI_SupplyOrderPassCreate` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateRequest request = io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateRequest.builder()
        .supply_order_id(123L)
        .vehicle(V1VehicleInfo.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateResponse response = client.seller().fboApi().supplyOrderPassCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_order_id` | `supply_order_id` | Long | 是 | 供应申请的标识符. |
| `vehicle` | `vehicle` | io.github.syttz.ozon4j.model.fbo.V1VehicleInfo | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 输入关于司机和汽车的数据状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/pass/status` |
| OperationId | `SupplyOrderAPI_SupplyOrderPassStatus` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusRequest request = io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusResponse response = client.seller().fboApi().supplyOrderPassStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关供应申请的详细信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/details` |
| OperationId | `SupplyOrderAPI_SupplyOrderDetails` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsRequest request = io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsRequest.builder()
        .order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsResponse response = client.seller().fboApi().supplyOrderDetails(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_id` | `order_id` | Long | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 臭氧库的装载量

| 项 | 值 |
| --- | --- |
| 接口 | `GET /v1/supplier/available_warehouses` |
| OperationId | `SupplierAPI_SupplierAvailableWarehouses` |
| 服务 | `FBO` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbo.V1SupplierAvailableWarehousesResponse response = client.seller().fboApi().supplierAvailableWarehouses();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbo.V1SupplierAvailableWarehousesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

