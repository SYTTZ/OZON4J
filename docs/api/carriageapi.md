# CarriageAPI（货运（Carriage））

> 货运（Carriage）：该服务共 **13** 个接口。
> Java 访问器：`client.seller().carriageAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/carriage/container/create`](#创建一个货物站) | 创建一个货物站 |
| `POST` | [`/v1/carriage/container/fill`](#填充货物站) | 填充货物站 |
| `POST` | [`/v1/carriage/container/approve`](#确认载体组合) | 确认载体组合 |
| `POST` | [`/v1/carriage/container/place-into`](#放置盒子在盘子上) | 放置盒子在盘子上 |
| `POST` | [`/v1/carriage/container/remove-postings`](#从货物位置删除) | 从货物位置删除 |
| `POST` | [`/v1/carriage/container/remove-from`](#删除盒子) | 删除盒子 |
| `POST` | [`/v1/carriage/container/cancel`](#取消货物位置) | 取消货物位置 |
| `POST` | [`/v1/carriage/container/list`](#获取货物排行列表) | 获取货物排行列表 |
| `POST` | [`/v1/carriage/container/get`](#获取有关货物位置的信息) | 获取有关货物位置的信息 |
| `POST` | [`/v1/carriage/container/status/get`](#获得fbs货物位的身份) | 获得FBS货物位的身份 |
| `POST` | [`/v1/carriage/container/task/info`](#获得货物位置任务状态) | 获得货物位置任务状态 |
| `POST` | [`/v1/carriage/container/document/get`](#获取货物地点的文件) | 获取货物地点的文件 |
| `POST` | [`/v1/carriage/container/label/get`](#获取按货物位置的标签) | 获取按货物位置的标签 |

---

## 创建一个货物站

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/create` |
| OperationId | `CarriageContainerCreate` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateRequest.builder()
        .cargo_type("示例值")
        .containers_count(123L)
        .sort_type("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateResponse response = client.seller().carriageAPIApi().carriageContainerCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargo_type` | `cargo_type` | String | 是 | 货物位置类型: - `box` 盒; - `pallet` 托盘. |
| `containers_count` | `containers_count` | Integer | 是 | 货物量. |
| `sort_type` | `sort_type` | String | 是 | 排序类型: - `sort` 排序; - `non-sort` 未排序. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 填充货物站

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/fill` |
| OperationId | `CarriageContainerFill` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillRequest.builder()
        .container_id(123L)
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillResponse response = client.seller().carriageAPIApi().carriageContainerFill(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_id` | `container_id` | Long | 是 | 货物位置标识符. |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 确认载体组合

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/approve` |
| OperationId | `CarriageContainerApprove` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveRequest.builder()
        .container_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveResponse response = client.seller().carriageAPIApi().carriageContainerApprove(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_ids` | `container_ids` | List<Long> | 是 | 卡车的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 放置盒子在盘子上

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/place-into` |
| OperationId | `CarriageContainerPlaceInto` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoRequest.builder()
        .child_container_ids(List.of())
        .parent_container_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoResponse response = client.seller().carriageAPIApi().carriageContainerPlaceInto(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `child_container_ids` | `child_container_ids` | List<Long> | 是 | 卡车的标识符. |
| `parent_container_id` | `parent_container_id` | Long | 是 | 货物包装位置标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 从货物位置删除

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/remove-postings` |
| OperationId | `CarriageContainerRemovePostings` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsRequest.builder()
        .container_id(123L)
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsResponse response = client.seller().carriageAPIApi().carriageContainerRemovePostings(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_id` | `container_id` | Long | 是 | 货物位置标识符. |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除盒子

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/remove-from` |
| OperationId | `CarriageContainerRemoveFrom` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromRequest.builder()
        .child_container_ids(List.of())
        .parent_container_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromResponse response = client.seller().carriageAPIApi().carriageContainerRemoveFrom(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `child_container_ids` | `child_container_ids` | List<Long> | 是 | 卡车的标识符. |
| `parent_container_id` | `parent_container_id` | Long | 是 | 货物包装位置标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 取消货物位置

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/cancel` |
| OperationId | `CarriageContainerCancel` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelRequest.builder()
        .container_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelResponse response = client.seller().carriageAPIApi().carriageContainerCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_ids` | `container_ids` | List<Long> | 是 | 卡车的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取货物排行列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/list` |
| OperationId | `CarriageContainerList` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequest.builder()
        .cursor("示例值")
        .filter(Carriagev1CarriageContainerListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListResponse response = client.seller().carriageAPIApi().carriageContainerList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的值数量. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关货物位置的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/get` |
| OperationId | `CarriageContainerGet` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetRequest.builder()
        .container_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetResponse response = client.seller().carriageAPIApi().carriageContainerGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_id` | `container_id` | Long | 是 | 货物位置标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得FBS货物位的身份

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/status/get` |
| OperationId | `CarriageContainerStatusGet` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetRequest.builder()
        .container_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetResponse response = client.seller().carriageAPIApi().carriageContainerStatusGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_ids` | `container_ids` | List<Long> | 是 | 卡车的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得货物位置任务状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/task/info` |
| OperationId | `CarriageContainerTaskInfo` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoRequest.builder()
        .task_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoResponse response = client.seller().carriageAPIApi().carriageContainerTaskInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `task_id` | `task_id` | Long |  | 答案是<a href="#operation/CarriageContainerFill">/v1/carriage/container/fill</a>或<a href="#operation/CarriageContainerAp... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取货物地点的文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/document/get` |
| OperationId | `CarriageContainerDocumentGet` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetRequest.builder()
        .container_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetResponse response = client.seller().carriageAPIApi().carriageContainerDocumentGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_ids` | `container_ids` | List<Long> | 是 | 卡车的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取按货物位置的标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/container/label/get` |
| OperationId | `CarriageContainerLabelGet` |
| 服务 | `CarriageAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetRequest request = io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetRequest.builder()
        .container_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetResponse response = client.seller().carriageAPIApi().carriageContainerLabelGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `container_ids` | `container_ids` | List<Long> |  | 卡车的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

