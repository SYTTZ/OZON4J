# FBS（FBS / rFBS 订单处理）

> FBS / rFBS 订单处理：该服务共 **25** 个接口。
> Java 访问器：`client.seller().fbsApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v3/posting/fbs/unfulfilled/list`](#未经过处理的发送列表) | 未经过处理的发送列表 |
| `POST` | [`/v4/posting/fbs/unfulfilled/list`](#获取未经处理的发送列表) | 获取未经处理的发送列表 |
| `POST` | [`/v3/posting/fbs/list`](#发送列表) | 发送列表 |
| `POST` | [`/v4/posting/fbs/list`](#获取发送列表) | 获取发送列表 |
| `POST` | [`/v3/posting/fbs/get`](#通过身份标识符获取发送信息) | 通过身份标识符获取发送信息 |
| `POST` | [`/v2/posting/fbs/get-by-barcode`](#通过字符串发送信息) | 通过字符串发送信息 |
| `POST` | [`/v3/posting/multiboxqty/set`](#显示多的箱数) | 显示多的箱数 |
| `POST` | [`/v2/posting/fbs/product/country/list`](#可用的制造国列表) | 可用的制造国列表 |
| `POST` | [`/v2/posting/fbs/product/country/set`](#添加有关制造商国家的信息) | 添加有关制造商国家的信息 |
| `POST` | [`/v1/posting/fbs/restrictions`](#获取接收点的限制) | 获取接收点的限制 |
| `POST` | [`/v2/posting/fbs/package-label`](#打印标签) | 打印标签 |
| `POST` | [`/v1/posting/fbs/package-label/create`](#创建一个下载标签的任务) | 创建一个下载标签的任务 |
| `POST` | [`/v2/posting/fbs/package-label/create`](#创建标签的任务) | 创建标签的任务 |
| `POST` | [`/v3/posting/fbs/package-label/create`](#创建标签的任务) | 创建标签的任务 |
| `POST` | [`/v1/posting/fbs/package-label/get`](#获取标签文件) | 获取标签文件 |
| `POST` | [`/v2/posting/fbs/package-label/get`](#获取标签文件) | 获取标签文件 |
| `POST` | [`/v1/posting/fbs/cancel-reason`](#取消发送的原因) | 取消发送的原因 |
| `POST` | [`/v2/posting/fbs/cancel-reason/list`](#取消发送的原因) | 取消发送的原因 |
| `POST` | [`/v2/posting/fbs/product/cancel`](#取消某些商品的发送) | 取消某些商品的发送 |
| `POST` | [`/v2/posting/fbs/cancel`](#取消发送) | 取消发送 |
| `POST` | [`/v2/posting/fbs/arbitration`](#打开发送的争议) | 打开发送的争议 |
| `POST` | [`/v2/posting/fbs/awaiting-delivery`](#转发到运输) | 转发到运输 |
| `POST` | [`/v1/posting/fbs/pick-up-code/verify`](#检查邮件代码) | 检查邮件代码 |
| `POST` | [`/v1/posting/global/etgb`](#欧元和人民币的海关申报) | 欧元和人民币的海关申报 |
| `POST` | [`/v1/posting/unpaid-legal/product/list`](#法律人订购的未付款商品列表) | 法律人订购的未付款商品列表 |

---

## 未经过处理的发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/fbs/unfulfilled/list` |
| OperationId | `PostingAPI_GetFbsPostingUnfulfilledList` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListRequest request = io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListRequest.builder()
        .dir("示例值")
        .filter(Postingv3GetFbsPostingUnfulfilledListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListResponse response = client.seller().fbsApi().getFbsPostingUnfulfilledList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `dir` | `dir` | String |  | 排序方向: - 随着增长的`asc`,随着减少的`desc`. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多1000, - 最少1. |
| `offset` | `offset` | Long | 是 | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbs.Postingv3FbsPostingWithParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取未经处理的发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/posting/fbs/unfulfilled/list` |
| OperationId | `PostingFbsUnfulfilledList` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest request = io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest.builder()
        .cursor("示例值")
        .filter(Postingv4PostingFbsUnfulfilledListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListResponse response = client.seller().fbsApi().postingFbsUnfulfilledList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequestSortDirEnum |  |  |
| `translit` | `translit` | Boolean |  | 要将地址从基里文中转换为拉丁文，请传 `true` |
| `with` | `with` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/fbs/list` |
| OperationId | `PostingAPI_GetFbsPostingListV3` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingListRequest request = io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingListRequest.builder()
        .dir("示例值")
        .filter(Postingv3GetFbsPostingListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingListResponseV3 response = client.seller().fbsApi().getFbsPostingListV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `dir` | `dir` | String |  | 排序方向: - 随着增长的`asc`,随着减少的`desc`. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多1000, - 最少1. |
| `offset` | `offset` | Long | 是 | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbs.Postingv3FbsPostingWithParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingListResponseV3`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/posting/fbs/list` |
| OperationId | `PostingFbsList` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequest request = io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequest.builder()
        .cursor("示例值")
        .filter(Postingv4PostingFbsListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListResponse response = client.seller().fbsApi().postingFbsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestSortDirEnum |  |  |
| `translit` | `translit` | Boolean |  | 要将地址从基里文中转换为拉丁文，请传 `true` |
| `with` | `with` | io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 通过身份标识符获取发送信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/fbs/get` |
| OperationId | `PostingAPI_GetFbsPostingV3` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingRequest request = io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingRequest.builder()
        .posting_number("示例值")
        .with(Postingv3FbsPostingWithParamsExamplars.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingResponseV3 response = client.seller().fbsApi().getFbsPostingV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发射标识符. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbs.Postingv3FbsPostingWithParamsExamplars |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingResponseV3`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 通过字符串发送信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/get-by-barcode` |
| OperationId | `PostingAPI_GetFbsPostingByBarcode` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingGetFbsPostingByBarcodeRequest request = io.github.syttz.ozon4j.model.fbs.PostingGetFbsPostingByBarcodeRequest.builder()
        .barcode("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V2FbsPostingResponse response = client.seller().fbsApi().getFbsPostingByBarcode(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingGetFbsPostingByBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `barcode` | `barcode` | String | 是 | 通过使用 [/v3/posting/fbs/get] () 方法获得发送码,在 `barcodes`或 `scanit` 参数中获得发送码. 查看 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V2FbsPostingResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 显示多的箱数

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/multiboxqty/set` |
| OperationId | `PostingAPI_PostingMultiBoxQtySetV3` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Request request = io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Request.builder()
        .posting_number("示例值")
        .multi_box_qty(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Response response = client.seller().fbsApi().postingMultiBoxQtySetV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 许多机器的发射标识符. |
| `multi_box_qty` | `multi_box_qty` | Long | 是 | 包装货物的盒子数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 可用的制造国列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/product/country/list` |
| OperationId | `PostingAPI_ListCountryProductFbsPostingV2` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListRequest request = io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListRequest.builder()
        .name_search("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListResponse response = client.seller().fbsApi().listCountryProductFbsPostingV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `name_search` | `name_search` | String |  | 通过线路过. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 添加有关制造商国家的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/product/country/set` |
| OperationId | `PostingAPI_SetCountryProductFbsPostingV2` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetRequest request = io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetRequest.builder()
        .posting_number("示例值")
        .product_id(123L)
        .country_iso_code("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetResponse response = client.seller().fbsApi().setCountryProductFbsPostingV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `product_id` | `product_id` | Long | 是 | 产品标识符在Ozon系统中  `product_id`. |
| `country_iso_code` | `country_iso_code` | String | 是 | 添加的国家两个字母的ISO_3166-1标准.可用生产国名单及其ISO代码可以通过 [/v2/posting/fbs/product/country/list](#operation/PostingAPI_ListCountryPro... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取接收点的限制

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/restrictions` |
| OperationId | `PostingAPI_GetRestrictions` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsRequest request = io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsResponse response = client.seller().fbsApi().getRestrictions(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 需要设定限制的发送号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 打印标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/package-label` |
| OperationId | `PostingAPI_PostingFBSPackageLabel` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingPostingFBSPackageLabelRequest request = io.github.syttz.ozon4j.model.fbs.PostingPostingFBSPackageLabelRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
String（Base64） response = client.seller().fbsApi().postingFBSPackageLabel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingPostingFBSPackageLabelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发射标识符. |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建一个下载标签的任务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/package-label/create` |
| OperationId | `PostingAPI_CreateLabelBatch` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest request = io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchResponse response = client.seller().fbsApi().createLabelBatch(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 需要标签的发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建标签的任务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/package-label/create` |
| OperationId | `PostingAPI_CreateLabelBatchV2` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest request = io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V2CreateLabelBatchResponse response = client.seller().fbsApi().createLabelBatchV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 需要标签的发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V2CreateLabelBatchResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建标签的任务

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/posting/fbs/package-label/create` |
| OperationId | `PostingFbsPackageLabelCreate` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateRequest request = io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateRequest.builder()
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateResponse response = client.seller().fbsApi().postingFbsPackageLabelCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 需要标签的发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取标签文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/package-label/get` |
| OperationId | `PostingAPI_GetLabelBatch` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchRequest request = io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchRequest.builder()
        .task_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchResponse response = client.seller().fbsApi().getLabelBatch(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `task_id` | `task_id` | Long | 是 | 答案方法的标签组建任务号码 [/v1/posting/fbs/package-label/create](#operation/PostingAPI_CreateLabelBatch). |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取标签文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/package-label/get` |
| OperationId | `PostingFbsPackageLabelGet` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetRequest request = io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetRequest.builder()
        .task_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetResponse response = client.seller().fbsApi().postingFbsPackageLabelGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `task_id` | `task_id` | Long | 是 | 答案方法中的任务标识符 [/v3/posting/fbs/package-label/create](#operation/PostingFbsPackageLabelCreate). |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 取消发送的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/cancel-reason` |
| OperationId | `PostingAPI_GetPostingFbsCancelReasonV1` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingCancelReasonRequest request = io.github.syttz.ozon4j.model.fbs.PostingCancelReasonRequest.builder()
        .related_posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.PostingCancelReasonResponse response = client.seller().fbsApi().getPostingFbsCancelReasonV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingCancelReasonRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `related_posting_numbers` | `related_posting_numbers` | List<String> | 是 | 发货号码. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingCancelReasonResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 取消发送的原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/cancel-reason/list` |
| OperationId | `PostingAPI_GetPostingFbsCancelReasonList` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbs.PostingCancelReasonListResponse response = client.seller().fbsApi().getPostingFbsCancelReasonList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingCancelReasonListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 取消某些商品的发送

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/product/cancel` |
| OperationId | `PostingAPI_CancelFbsPostingProduct` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelRequest request = io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelRequest.builder()
        .cancel_reason_id(123L)
        .cancel_reason_message("示例值")
        .items(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelResponse response = client.seller().fbsApi().cancelFbsPostingProduct(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cancel_reason_id` | `cancel_reason_id` | Long | 是 | 取消货物发送的原因的标识. |
| `cancel_reason_message` | `cancel_reason_message` | String | 是 | 必须的字段. 取消的信息. |
| `items` | `items` | List<io.github.syttz.ozon4j.model.fbs.PostingProductCancelRequestItem> | 是 | 商品信息. |
| `posting_number` | `posting_number` | String | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 取消发送

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/cancel` |
| OperationId | `PostingAPI_CancelFbsPosting` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingCancelFbsPostingRequest request = io.github.syttz.ozon4j.model.fbs.PostingCancelFbsPostingRequest.builder()
        .cancel_reason_id(123L)
        .cancel_reason_message("示例值")
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse response = client.seller().fbsApi().cancelFbsPosting(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingCancelFbsPostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cancel_reason_id` | `cancel_reason_id` | Long | 是 | 取消发货的原因的标识. |
| `cancel_reason_message` | `cancel_reason_message` | String |  | 如果是`cancel_reason_id = 402`,则必须设置. |
| `posting_number` | `posting_number` | String | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 打开发送的争议

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/arbitration` |
| OperationId | `PostingAPI_MoveFbsPostingToArbitration` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.PostingMovePostingRequest request = io.github.syttz.ozon4j.model.fbs.PostingMovePostingRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse response = client.seller().fbsApi().moveFbsPostingToArbitration(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.PostingMovePostingRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 转发到运输

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/awaiting-delivery` |
| OperationId | `PostingAPI_MoveFbsPostingToAwaitingDelivery` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V2MovePostingToAwaitingDeliveryRequest request = io.github.syttz.ozon4j.model.fbs.V2MovePostingToAwaitingDeliveryRequest.builder()
        .posting_number(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse response = client.seller().fbsApi().moveFbsPostingToAwaitingDelivery(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V2MovePostingToAwaitingDeliveryRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | List<String> | 是 | 发送标识符. 一个请求的最大数量是100. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 检查邮件代码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/pick-up-code/verify` |
| OperationId | `PostingAPI_PostingFBSPickupCodeVerify` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyRequest request = io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyRequest.builder()
        .pickup_code("示例值")
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyResponse response = client.seller().fbsApi().postingFBSPickupCodeVerify(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `pickup_code` | `pickup_code` | String | 是 | 这是一个快递代码. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 欧元和人民币的海关申报

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/global/etgb` |
| OperationId | `PostingAPI_GetEtgb` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1GetEtgbRequest request = io.github.syttz.ozon4j.model.fbs.V1GetEtgbRequest.builder()
        .date(GetEtgbRequestDate.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1GetEtgbResponse response = client.seller().fbsApi().getEtgb(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1GetEtgbRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date` | `date` | io.github.syttz.ozon4j.model.fbs.GetEtgbRequestDate | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1GetEtgbResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 法律人订购的未付款商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/unpaid-legal/product/list` |
| OperationId | `PostingAPI_UnpaidLegalProductList` |
| 服务 | `FBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListRequest request = io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListRequest.builder()
        .cursor("示例值")
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListResponse response = client.seller().fbsApi().unpaidLegalProductList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Integer | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

