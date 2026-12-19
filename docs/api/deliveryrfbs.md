# DeliveryrFBS（rFBS 发货单）

> rFBS 发货单：该服务共 **7** 个接口。
> Java 访问器：`client.seller().deliveryrFBSApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/fbs/posting/tracking-number/set`](#添加轨迹号码) | 添加轨迹号码 |
| `POST` | [`/v2/fbs/posting/delivering`](#转换到-可供货单) | 转换到 可供货单 |
| `POST` | [`/v2/fbs/posting/last-mile`](#改变状态为-最后一英里) | 改变状态为 最后一英里 |
| `POST` | [`/v2/fbs/posting/delivered`](#转换到-已供货单) | 转换到 已供货单 |
| `POST` | [`/v1/posting/fbs/timeslot/change-restrictions`](#延迟交付的可用日期) | 延迟交付的可用日期 |
| `POST` | [`/v1/posting/fbs/timeslot/set`](#延迟到到达日期) | 延迟到到达日期 |
| `POST` | [`/v1/posting/cutoff/set`](#指定发送日期) | 指定发送日期 |

---

## 添加轨迹号码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/fbs/posting/tracking-number/set` |
| OperationId | `PostingAPI_FbsPostingTrackingNumberSet` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingTrackingNumberSetRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingTrackingNumberSetRequest.builder()
        .tracking_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse response = client.seller().deliveryrFBSApi().fbsPostingTrackingNumberSet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingTrackingNumberSetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `tracking_numbers` | `tracking_numbers` | List<io.github.syttz.ozon4j.model.deliveryrfbs.FbsPostingTrackingNumberSetRequestTrackingNumber> | 是 | 配对的行列,发送标识符, |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 转换到 可供货单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/fbs/posting/delivering` |
| OperationId | `PostingAPI_FbsPostingDelivering` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveringRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveringRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse response = client.seller().deliveryrFBSApi().fbsPostingDelivering(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveringRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 改变状态为 最后一英里

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/fbs/posting/last-mile` |
| OperationId | `PostingAPI_FbsPostingLastMile` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingLastMileRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingLastMileRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse response = client.seller().deliveryrFBSApi().fbsPostingLastMile(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingLastMileRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 转换到 已供货单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/fbs/posting/delivered` |
| OperationId | `PostingAPI_FbsPostingDelivered` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveredRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveredRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse response = client.seller().deliveryrFBSApi().fbsPostingDelivered(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveredRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 延迟交付的可用日期

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/timeslot/change-restrictions` |
| OperationId | `PostingAPI_PostingTimeslotChangeRestrictions` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsResponse response = client.seller().deliveryrFBSApi().postingTimeslotChangeRestrictions(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 延迟到到达日期

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/timeslot/set` |
| OperationId | `PostingAPI_SetPostingTimeslot` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetRequest.builder()
        .new_timeslot(V1PostingFbsTimeslotSetNewTimeslot.builder().build())
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetResponse response = client.seller().deliveryrFBSApi().setPostingTimeslot(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `new_timeslot` | `new_timeslot` | io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetNewTimeslot | 是 |  |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 指定发送日期

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/cutoff/set` |
| OperationId | `PostingAPI_SetPostingCutoff` |
| 服务 | `DeliveryrFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffRequest request = io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffRequest.builder()
        .new_cutoff_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffResponse response = client.seller().deliveryrFBSApi().setPostingCutoff(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `new_cutoff_date` | `new_cutoff_date` | OffsetDateTime | 是 | 现在是新发货日期. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

