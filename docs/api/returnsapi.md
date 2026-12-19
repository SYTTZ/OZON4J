# ReturnsAPI（FBO / FBS 退货）

> FBO / FBS 退货：该服务共 **4** 个接口。
> Java 访问器：`client.seller().returnsAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/returns/list`](#关于fbo和fbs回报的信息) | 关于FBO和FBS回报的信息 |
| `POST` | [`/v1/returns/settings/utilization/history`](#获取自动利用变更历史) | 获取自动利用变更历史 |
| `POST` | [`/v1/returns/settings/utilization/info`](#获取自动使用设置) | 获取自动使用设置 |
| `POST` | [`/v1/returns/settings/utilization/update`](#更新自动使用设置) | 更新自动使用设置 |

---

## 关于FBO和FBS回报的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/list` |
| OperationId | `returnsList` |
| 服务 | `ReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListRequest request = io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListRequest.builder()
        .filter(GetReturnsListRequestFilter.builder().build())
        .limit(123L)
        .last_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListResponse response = client.seller().returnsAPIApi().returnsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.returnsapi.GetReturnsListRequestFilter |  |  |
| `limit` | `limit` | Integer | 是 | 返回的数量. 最多值 500. |
| `last_id` | `last_id` | Long |  | 查看最新的回报标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取自动利用变更历史

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/settings/utilization/history` |
| OperationId | `UtilizationHistory` |
| 服务 | `ReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationHistoryResponse response = client.seller().returnsAPIApi().utilizationHistory();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationHistoryResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取自动使用设置

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/settings/utilization/info` |
| OperationId | `UtilizationInfo` |
| 服务 | `ReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationInfoResponse response = client.seller().returnsAPIApi().utilizationInfo();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新自动使用设置

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/settings/utilization/update` |
| OperationId | `UtilizationUpdate` |
| 服务 | `ReturnsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationUpdateRequest request = io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationUpdateRequest.builder()
        .utilization_price(ReturnsSettingsUtilizationUpdateRequestUtilizationPrice.builder().build())
        .utilization_price_defects(ReturnsSettingsUtilizationUpdateRequestUtilizationPriceDefects.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().returnsAPIApi().utilizationUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `utilization_price` | `utilization_price` | io.github.syttz.ozon4j.model.returnsapi.ReturnsSettingsUtilizationUpdateRequestUtilizationPrice | 是 |  |
| `utilization_price_defects` | `utilization_price_defects` | io.github.syttz.ozon4j.model.returnsapi.ReturnsSettingsUtilizationUpdateRequestUtilizationPriceDefects | 是 |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

