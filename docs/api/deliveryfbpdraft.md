# DeliveryFBPDraft（FBP 供货草稿）

> FBP 供货草稿：该服务共 **3** 个接口。
> Java 访问器：`client.seller().deliveryFBPDraftApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/warehouse/list`](#获取合作仓库的列表) | 获取合作仓库的列表 |
| `POST` | [`/v1/fbp/draft/get`](#获取有关供应的图案信息) | 获取有关供应的图案信息 |
| `POST` | [`/v1/fbp/draft/list`](#供应图表) | 供应图表 |

---

## 获取合作仓库的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/warehouse/list` |
| OperationId | `FbpWarehouseList` |
| 服务 | `DeliveryFBPDraft` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpWarehouseListResponse response = client.seller().deliveryFBPDraftApi().fbpWarehouseList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpWarehouseListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关供应的图案信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/get` |
| OperationId | `FbpAPI_FbpDraftGet` |
| 服务 | `DeliveryFBPDraft` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetRequest request = io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetResponse response = client.seller().deliveryFBPDraftApi().fbpDraftGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 供应图表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/list` |
| OperationId | `FbpAPI_FbpDraftList` |
| 服务 | `DeliveryFBPDraft` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListRequest request = io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListRequest.builder()
        .count(123L)
        .last_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListResponse response = client.seller().deliveryFBPDraftApi().fbpDraftList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `count` | `count` | Integer | 是 | 答案中的元素数量. |
| `last_id` | `last_id` | Long |  | 页面上最后值标识符. 完成第一个查询时,请将这个字段空置. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

