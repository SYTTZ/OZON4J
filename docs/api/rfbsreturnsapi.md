# RFBSReturnsAPI（rFBS 退货）

> rFBS 退货：该服务共 **3** 个接口。
> Java 访问器：`client.seller().rfbsReturnsAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/returns/rfbs/list`](#返回申请列表) | 返回申请列表 |
| `POST` | [`/v2/returns/rfbs/get`](#关于退货申请的信息) | 关于退货申请的信息 |
| `POST` | [`/v1/returns/rfbs/action/set`](#转发可用的-rfbs回复操作) | 转发可用的 rFBS回复操作 |

---

## 返回申请列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/returns/rfbs/list` |
| OperationId | `RFBSReturnsAPI_ReturnsRfbsListV2` |
| 服务 | `RFBSReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListRequest request = io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListRequest.builder()
        .filter(V2ReturnsRfbsFilter.builder().build())
        .last_id(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListResponse response = client.seller().rfbsReturnsAPIApi().returnsRfbsListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsFilter |  |  |
| `last_id` | `last_id` | Integer |  | 在页面上最后值的识别符 `return_id`. |
| `limit` | `limit` | Integer | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 关于退货申请的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/returns/rfbs/get` |
| OperationId | `RFBSReturnsAPI_ReturnsRfbsGetV2` |
| 服务 | `RFBSReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetRequest request = io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetRequest.builder()
        .return_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetResponse response = client.seller().rfbsReturnsAPIApi().returnsRfbsGetV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `return_id` | `return_id` | Long | 是 | 返回申请的标识符. 通过 [/v2/returns/rfbs/list](#operation/RFBSReturnsAPI_ReturnsRfbsListV2) 获取. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 转发可用的 rFBS回复操作

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/rfbs/action/set` |
| OperationId | `ReturnsAPI_ReturnsRfbsActionSet` |
| 服务 | `RFBSReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.rfbsreturns.V1ReturnsRfbsActionSetRequest request = io.github.syttz.ozon4j.model.rfbsreturns.V1ReturnsRfbsActionSetRequest.builder()
        .comment("示例值")
        .compensation_amount(0.0)
        .id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().rfbsReturnsAPIApi().returnsRfbsActionSet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.rfbsreturns.V1ReturnsRfbsActionSetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `comment` | `comment` | String |  | 卖家的评论. 对于`id: -1`和`id: -10`来说是必须的. |
| `compensation_amount` | `compensation_amount` | Double |  | 补偿金是必须的. |
| `id` | `id` | Integer |  | 通过 [/v2/returns/rfbs/get] 获取可用的 `returns.available_actions` 操作. |
| `rejection_reason_id` | `rejection_reason_id` | Integer |  | 取消原因的标识符. 必须用于`id: -1`和`id: -10`. 通过 [/v2/returns/rfbs/get] (#operation/RFBSReturnsAPI_ReturnsRfbsGetV2) 获取取取消`return... |
| `return_for_back_way` | `return_for_back_way` | Double |  | 收取收费的金额. 负值等于`0`. |
| `return_id` | `return_id` | Long | 是 | 退款申请的标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

