# FboPostingAPI（FBO 发货单）

> FBO 发货单：该服务共 **3** 个接口。
> Java 访问器：`client.seller().fboPostingAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/posting/cancel`](#取消订单中的发送) | 取消订单中的发送 |
| `POST` | [`/v1/posting/cancel/status`](#检查取消发送状态) | 检查取消发送状态 |
| `POST` | [`/v1/posting/marks`](#收到出货的标记) | 收到出货的标记 |

---

## 取消订单中的发送

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/cancel` |
| OperationId | `PostingAPI_PostingCancel` |
| 服务 | `FboPostingAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fboposting.V1PostingCancelRequest request = io.github.syttz.ozon4j.model.fboposting.V1PostingCancelRequest.builder()
        .posting_number("示例值")
        .reason_id(123L)
        .reason_message("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fboposting.V1PostingCancelResponse response = client.seller().fboPostingAPIApi().postingCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fboposting.V1PostingCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `reason_id` | `reason_id` | Integer | 是 | 取消的原因的标识. |
| `reason_message` | `reason_message` | String |  | 更多关于取消的信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fboposting.V1PostingCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查取消发送状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/cancel/status` |
| OperationId | `PostingAPI_PostingCancelStatus` |
| 服务 | `FboPostingAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusRequest request = io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusResponse response = client.seller().fboPostingAPIApi().postingCancelStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String |  | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 收到出货的标记

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/marks` |
| OperationId | `PostingAPI_PostingMarks` |
| 服务 | `FboPostingAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fboposting.V1PostingMarksRequest request = io.github.syttz.ozon4j.model.fboposting.V1PostingMarksRequest.builder()
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fboposting.V1PostingMarksResponse response = client.seller().fboPostingAPIApi().postingMarks(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fboposting.V1PostingMarksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_numbers` | `posting_numbers` | List<String> |  | 发送标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fboposting.V1PostingMarksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

