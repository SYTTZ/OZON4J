# FBS&rFBSMarks（FBS/rFBS 标记码）

> FBS/rFBS 标记码：该服务共 **7** 个接口。
> Java 访问器：`client.seller().fbsrfbsMarksApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v4/posting/fbs/ship`](#收集订单-4-版本) | 收集订单 (4 版本) |
| `POST` | [`/v4/posting/fbs/ship/package`](#部分组装发送-4-版本) | 部分组装发送 (4 版本) |
| `POST` | [`/v6/fbs/posting/product/exemplar/set`](#检查和保存这些副本的数据) | 检查和保存这些副本的数据 |
| `POST` | [`/v6/fbs/posting/product/exemplar/create-or-get`](#获取创建的副本数据) | 获取创建的副本数据 |
| `POST` | [`/v5/fbs/posting/product/exemplar/status`](#获得添加副本的身份) | 获得添加副本的身份 |
| `POST` | [`/v5/fbs/posting/product/exemplar/validate`](#标记码的验证) | 标记码的验证 |
| `POST` | [`/v1/fbs/posting/product/exemplar/update`](#更新本数据) | 更新本数据 |

---

## 收集订单 (4 版本)

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/posting/fbs/ship` |
| OperationId | `PostingAPI_ShipFbsPostingV4` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Request request = io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Request.builder()
        .packages("示例值")
        .posting_number("示例值")
        .with(FbsPostingShipV4RequestWith.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Response response = client.seller().fbsrfbsMarksApi().shipFbsPostingV4(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `packages` | `packages` | List<io.github.syttz.ozon4j.model.fbsr.FbsPostingShipV4RequestPackage> | 是 | 每个包装都包含了订单分类的货物列表. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `with` | `with` | io.github.syttz.ozon4j.model.fbsr.FbsPostingShipV4RequestWith |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 部分组装发送 (4 版本)

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/posting/fbs/ship/package` |
| OperationId | `PostingAPI_ShipFbsPostingPackage` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Request request = io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Request.builder()
        .posting_number("示例值")
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Response response = client.seller().fbsrfbsMarksApi().shipFbsPostingPackage(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `products` | `products` | List<io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4RequestProduct> |  | 货物清单正在发货. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查和保存这些副本的数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v6/fbs/posting/product/exemplar/set` |
| OperationId | `PostingAPI_FbsPostingProductExemplarSetV6` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarSetV6Request request = io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarSetV6Request.builder()
        .multi_box_qty(123L)
        .posting_number("示例值")
        .products(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().fbsrfbsMarksApi().fbsPostingProductExemplarSetV6(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarSetV6Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `multi_box_qty` | `multi_box_qty` | Integer |  | 包装货物的盒子数量. |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `products` | `products` | List<io.github.syttz.ozon4j.model.fbsr.FbsPostingProductExemplarSetV6RequestProducts> | 是 | 商品列表. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取创建的副本数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v6/fbs/posting/product/exemplar/create-or-get` |
| OperationId | `PostingAPI_FbsPostingProductExemplarCreateOrGetV6` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Request request = io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Request.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Response response = client.seller().fbsrfbsMarksApi().fbsPostingProductExemplarCreateOrGetV6(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得添加副本的身份

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v5/fbs/posting/product/exemplar/status` |
| OperationId | `PostingAPI_FbsPostingProductExemplarStatusV5` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Request request = io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Request.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Response response = client.seller().fbsrfbsMarksApi().fbsPostingProductExemplarStatusV5(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 标记码的验证

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v5/fbs/posting/product/exemplar/validate` |
| OperationId | `PostingAPI_FbsPostingProductExemplarValidateV5` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Request request = io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Request.builder()
        .posting_number("示例值")
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Response response = client.seller().fbsrfbsMarksApi().fbsPostingProductExemplarValidateV5(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |
| `products` | `products` | List<io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5RequestProduct> | 是 | 商品列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新本数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbs/posting/product/exemplar/update` |
| OperationId | `PostingAPI_FbsPostingProductExemplarUpdate` |
| 服务 | `FBS&rFBSMarks` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbsr.V1FbsPostingProductExemplarUpdateRequest request = io.github.syttz.ozon4j.model.fbsr.V1FbsPostingProductExemplarUpdateRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().fbsrfbsMarksApi().fbsPostingProductExemplarUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbsr.V1FbsPostingProductExemplarUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

