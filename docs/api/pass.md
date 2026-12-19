# Pass（通行证（自提预约））

> 通行证（自提预约）：该服务共 **7** 个接口。
> Java 访问器：`client.seller().passApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/pass/list`](#允许的列表) | 允许的列表 |
| `POST` | [`/v1/carriage/pass/create`](#创建一个通行证) | 创建一个通行证 |
| `POST` | [`/v1/carriage/pass/update`](#更新过口号) | 更新过口号 |
| `POST` | [`/v1/carriage/pass/delete`](#删除错误) | 删除错误 |
| `POST` | [`/v1/return/pass/create`](#创建回归通行证) | 创建回归通行证 |
| `POST` | [`/v1/return/pass/update`](#更新返回的通行) | 更新返回的通行 |
| `POST` | [`/v1/return/pass/delete`](#删除返回的通行) | 删除返回的通行 |

---

## 允许的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pass/list` |
| OperationId | `PassList` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListRequest request = io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListRequest.builder()
        .cursor("示例值")
        .filter(ArrivalPassListRequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListResponse response = client.seller().passApi().passList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.pass.ArrivalPassListRequestFilter |  |  |
| `limit` | `limit` | Integer | 是 | 限制了答案记录数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建一个通行证

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/pass/create` |
| OperationId | `carriagePassCreate` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequest request = io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequest.builder()
        .arrival_passes(List.of())
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateResponse response = client.seller().passApi().carriagePassCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_passes` | `arrival_passes` | List<io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequestArrivalPass> | 是 | 排名名. |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新过口号

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/pass/update` |
| OperationId | `carriagePassUpdate` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequest request = io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequest.builder()
        .arrival_passes(List.of())
        .carriage_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().passApi().carriagePassUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_passes` | `arrival_passes` | List<io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequestArrivalPass> | 是 | 排名名. |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除错误

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/pass/delete` |
| OperationId | `carriagePassDelete` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassDeleteRequest request = io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassDeleteRequest.builder()
        .arrival_pass_ids(List.of())
        .carriage_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().passApi().carriagePassDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_pass_ids` | `arrival_pass_ids` | List<Long> | 是 | 通过标识符. |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建回归通行证

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/pass/create` |
| OperationId | `returnPassCreate` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequest request = io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequest.builder()
        .arrival_passes(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateResponse response = client.seller().passApi().returnPassCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_passes` | `arrival_passes` | List<io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequestArrivalPass> | 是 | 排名名. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新返回的通行

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/pass/update` |
| OperationId | `returnPassUpdate` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequest request = io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequest.builder()
        .arrival_passes(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().passApi().returnPassUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_passes` | `arrival_passes` | List<io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequestArrivalPass> | 是 | 排名名. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除返回的通行

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/pass/delete` |
| OperationId | `returnPassDelete` |
| 服务 | `Pass` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassDeleteRequest request = io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassDeleteRequest.builder()
        .arrival_pass_ids(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().passApi().returnPassDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `arrival_pass_ids` | `arrival_pass_ids` | List<Long> | 是 | 通过标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

