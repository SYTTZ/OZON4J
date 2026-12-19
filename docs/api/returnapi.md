# ReturnAPI（退货运输）

> 退货运输：该服务共 **8** 个接口。
> Java 访问器：`client.seller().returnAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/returns/company/fbs/info`](#收回的数量) | 收回的数量 |
| `POST` | [`/v1/return/giveout/is-enabled`](#检查通过条码获得回运的可能性) | 检查通过条码获得回运的可能性 |
| `POST` | [`/v1/return/giveout/list`](#返回货物列表) | 返回货物列表 |
| `POST` | [`/v1/return/giveout/info`](#返回货物的信息) | 返回货物的信息 |
| `POST` | [`/v1/return/giveout/barcode`](#返回发货的条码值) | 返回发货的条码值 |
| `POST` | [`/v1/return/giveout/get-pdf`](#获取返回货物的编码) | 获取返回货物的编码 |
| `POST` | [`/v1/return/giveout/get-png`](#获取返回-png-格式的条码) | 获取返回 PNG 格式的条码 |
| `POST` | [`/v1/return/giveout/barcode-reset`](#创建新的字符串) | 创建新的字符串 |

---

## 收回的数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/returns/company/fbs/info` |
| OperationId | `returnsCompanyFBSInfo` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequest request = io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequest.builder()
        .filter(V1ReturnsCompanyFbsInfoRequestFilter.builder().build())
        .pagination(ReturnsCompanyFbsInfoRequestPagination.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoResponse response = client.seller().returnAPIApi().returnsCompanyFBSInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequestFilter |  |  |
| `pagination` | `pagination` | io.github.syttz.ozon4j.model.returnapi.ReturnsCompanyFbsInfoRequestPagination | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查通过条码获得回运的可能性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/is-enabled` |
| OperationId | `ReturnAPI_GiveoutIsEnabled` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.returnapi.V1GiveoutIsEnabledResponse response = client.seller().returnAPIApi().giveoutIsEnabled();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnapi.V1GiveoutIsEnabledResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 返回货物列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/list` |
| OperationId | `ReturnAPI_GiveoutList` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.returnapi.V1GiveoutListRequest request = io.github.syttz.ozon4j.model.returnapi.V1GiveoutListRequest.builder()
        .last_id(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.returnapi.V1GiveoutListResponse response = client.seller().returnAPIApi().giveoutList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.returnapi.V1GiveoutListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | Long |  | 页面上最后一个值的标识符. |
| `limit` | `limit` | Long | 是 | 答案中的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnapi.V1GiveoutListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 返回货物的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/info` |
| OperationId | `ReturnAPI_GiveoutInfo` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoRequest request = io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoRequest.builder()
        .giveout_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoResponse response = client.seller().returnAPIApi().giveoutInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `giveout_id` | `giveout_id` | Long | 是 | 运输标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 返回发货的条码值

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/barcode` |
| OperationId | `ReturnAPI_GiveoutGetBarcode` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.returnapi.V1GiveoutGetBarcodeResponse response = client.seller().returnAPIApi().giveoutGetBarcode();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.returnapi.V1GiveoutGetBarcodeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取返回货物的编码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/get-pdf` |
| OperationId | `ReturnAPI_GiveoutGetPDF` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
String（Base64） response = client.seller().returnAPIApi().giveoutGetPDF();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取返回 PNG 格式的条码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/get-png` |
| OperationId | `ReturnAPI_GiveoutGetPNG` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
String（Base64） response = client.seller().returnAPIApi().giveoutGetPNG();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建新的字符串

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/return/giveout/barcode-reset` |
| OperationId | `ReturnAPI_GiveoutBarcodeReset` |
| 服务 | `ReturnAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
String（Base64） response = client.seller().returnAPIApi().giveoutBarcodeReset();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

