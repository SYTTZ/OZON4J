# DeliveryFBP（FBP 供货）

> FBP 供货：该服务共 **11** 个接口。
> Java 访问器：`client.seller().deliveryFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/act-from/create`](#创建接收文件) | 创建接收文件 |
| `POST` | [`/v1/fbp/act-from/get`](#获取接收行为生成状态) | 获取接收行为生成状态 |
| `POST` | [`/v1/fbp/act-to/create`](#生成交通上传单) | 生成交通上传单 |
| `POST` | [`/v1/fbp/act-to/get`](#获得交通上发行地位) | 获得交通上发行地位 |
| `POST` | [`/v1/fbp/archive/get`](#获取完成的交付信息) | 获取完成的交付信息 |
| `POST` | [`/v1/fbp/archive/list`](#获取完成的输送列表) | 获取完成的输送列表 |
| `POST` | [`/v1/fbp/label/create`](#给一个代码生成任务) | 给一个代码生成任务 |
| `POST` | [`/v1/fbp/label/get`](#获取标签生成任务状态) | 获取标签生成任务状态 |
| `POST` | [`/v1/fbp/order/get`](#获取具体的供应信息) | 获取具体的供应信息 |
| `POST` | [`/v1/fbp/order/list`](#获取输送列表) | 获取输送列表 |
| `POST` | [`/v1/posting/fbp/list`](#获取发送列表) | 获取发送列表 |

---

## 创建接收文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/act-from/create` |
| OperationId | `FbpAPI_FbpCreateAct` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateActRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateActRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateActResponse response = client.seller().deliveryFBPApi().fbpCreateAct(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateActRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateActResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取接收行为生成状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/act-from/get` |
| OperationId | `FbpAPI_FbpCheckActState` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckActStateRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckActStateRequest.builder()
        .file_uuid("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckActStateResponse response = client.seller().deliveryFBPApi().fbpCheckActState(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckActStateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `file_uuid` | `file_uuid` | String | 是 | 接待证件的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckActStateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 生成交通上传单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/act-to/create` |
| OperationId | `FbpAPI_FbpCreateConsignmentNote` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteResponse response = client.seller().deliveryFBPApi().fbpCreateConsignmentNote(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得交通上发行地位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/act-to/get` |
| OperationId | `FbpAPI_FbpCheckConsignmentNoteState` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateRequest.builder()
        .code("示例值")
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateResponse response = client.seller().deliveryFBPApi().fbpCheckConsignmentNoteState(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `code` | `code` | String | 是 | 交通卡的标识符. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取完成的交付信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/archive/get` |
| OperationId | `FbpAPI_FbpArchiveGet` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveGetRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveGetRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveGetResponse response = client.seller().deliveryFBPApi().fbpArchiveGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取完成的输送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/archive/list` |
| OperationId | `FbpAPI_FbpArchiveList` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveListRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveListRequest.builder()
        .count("示例值")
        .last_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveListResponse response = client.seller().deliveryFBPApi().fbpArchiveList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `count` | `count` | Long | 是 | 答案中的元素数量. |
| `last_id` | `last_id` | Long |  | 页面上最后值标识符. 完成第一个查询时,请将这个字段空置. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpArchiveListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 给一个代码生成任务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/label/create` |
| OperationId | `FbpAPI_FbpCreateLabel` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateLabelRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateLabelRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateLabelResponse response = client.seller().deliveryFBPApi().fbpCreateLabel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateLabelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpCreateLabelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取标签生成任务状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/label/get` |
| OperationId | `FbpAPI_FbpGetLabel` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpGetLabelRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpGetLabelRequest.builder()
        .code("示例值")
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpGetLabelResponse response = client.seller().deliveryFBPApi().fbpGetLabel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpGetLabelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `code` | `code` | String | 是 | 标签生成任务标识符. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpGetLabelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取具体的供应信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/get` |
| OperationId | `FbpAPI_FbpOrderGet` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderGetRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderGetRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderGetResponse response = client.seller().deliveryFBPApi().fbpOrderGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取输送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/order/list` |
| OperationId | `FbpAPI_FbpOrderList` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderListRequest request = io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderListRequest.builder()
        .count(123L)
        .last_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderListResponse response = client.seller().deliveryFBPApi().fbpOrderList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `count` | `count` | Integer | 是 | 交货量是负责任的. |
| `last_id` | `last_id` | Long |  | 页面上最后的货物标识符. 为了第一个查询,请空置这个字段. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.V1FbpOrderListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbp/list` |
| OperationId | `PostingFbpList` |
| 服务 | `DeliveryFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequest request = io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequest.builder()
        .cursor("示例值")
        .filter(Postingv1PostingFbpListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListResponse response = client.seller().deliveryFBPApi().postingFbpList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `sort_by` | `sort_by` | String |  | 根据发送的分类参数: - 根据最后一次变更状态的日期,`last_change_status_date` ; - 根据处理开始的日期,`in_process_at`. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbp.Postingv1PostingFbpListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

