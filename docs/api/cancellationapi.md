# CancellationAPI（取消订单）

> 取消订单：该服务共 **3** 个接口。
> Java 访问器：`client.seller().cancellationAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/conditional-cancellation/list`](#获取取取消rfbs申请列表) | 获取取取消rFBS申请列表 |
| `POST` | [`/v2/conditional-cancellation/approve`](#确认取消rfbs的申请) | 确认取消rFBS的申请 |
| `POST` | [`/v2/conditional-cancellation/reject`](#拒绝取消-rfbs的申请) | 拒绝取消 rFBS的申请 |

---

## 获取取取消rFBS申请列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/conditional-cancellation/list` |
| OperationId | `CancellationAPI_GetConditionalCancellationListV2` |
| 服务 | `CancellationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Request request = io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Request.builder()
        .filters(GetConditionalCancellationListV2RequestFilters.builder().build())
        .last_id(123L)
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Response response = client.seller().cancellationAPIApi().getConditionalCancellationListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filters` | `filters` | io.github.syttz.ozon4j.model.cancellationapi.GetConditionalCancellationListV2RequestFilters |  |  |
| `last_id` | `last_id` | Long |  | 页面上最后值标识符. 完成第一个查询时,请将这个字段空置. |
| `limit` | `limit` | Integer | 是 | 答复申请数量. |
| `with` | `with` | io.github.syttz.ozon4j.model.cancellationapi.GetConditionalCancellationListV2RequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 确认取消rFBS的申请

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/conditional-cancellation/approve` |
| OperationId | `CancellationAPI_ConditionalCancellationApproveV2` |
| 服务 | `CancellationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
OzonHttpClient.Empty response = client.seller().cancellationAPIApi().conditionalCancellationApproveV2();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 拒绝取消 rFBS的申请

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/conditional-cancellation/reject` |
| OperationId | `CancellationAPI_ConditionalCancellationRejectV2` |
| 服务 | `CancellationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
OzonHttpClient.Empty response = client.seller().cancellationAPIApi().conditionalCancellationRejectV2();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

