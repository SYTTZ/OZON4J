# Digital（数字商品）

> 数字商品：该服务共 **3** 个接口。
> Java 访问器：`client.seller().digitalApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/posting/digital/codes/upload`](#输送数字商品的代码) | 输送数字商品的代码 |
| `POST` | [`/v1/posting/digital/list`](#获取发送列表) | 获取发送列表 |
| `POST` | [`/v1/product/digital/stocks/import`](#更新数字商品数量) | 更新数字商品数量 |

---

## 输送数字商品的代码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/digital/codes/upload` |
| OperationId | `UploadPostingCodes` |
| 服务 | `Digital` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesRequest request = io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesRequest.builder()
        .exemplars_by_sku(List.of())
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesResponse response = client.seller().digitalApi().uploadPostingCodes(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `exemplars_by_sku` | `exemplars_by_sku` | List<io.github.syttz.ozon4j.model.digital.UploadPostingCodesRequestPostingLineExemplarInfo> |  | 数字商品代码数据 |
| `posting_number` | `posting_number` | String |  | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/digital/list` |
| OperationId | `ListPostingCodes` |
| 服务 | `Digital` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.digital.V1ListPostingCodesRequest request = io.github.syttz.ozon4j.model.digital.V1ListPostingCodesRequest.builder()
        .dir(DirEnum.builder().build())
        .filter(ListPostingCodesRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.digital.V1ListPostingCodesResponse response = client.seller().digitalApi().listPostingCodes(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.digital.V1ListPostingCodesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `dir` | `dir` | io.github.syttz.ozon4j.model.digital.DirEnum |  |  |
| `filter` | `filter` | io.github.syttz.ozon4j.model.digital.ListPostingCodesRequestFilter |  |  |
| `limit` | `limit` | Long |  | 答案中的值数: - 最多1000, - 最少1. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果`offset = 10`,答案将从第11个元素开始.最大值是20000. |
| `with` | `with` | io.github.syttz.ozon4j.model.digital.ListPostingCodesRequestWithParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.digital.V1ListPostingCodesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新数字商品数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/digital/stocks/import` |
| OperationId | `DigitalProductAPI_StocksImport` |
| 服务 | `Digital` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.digital.V1StocksImportRequest request = io.github.syttz.ozon4j.model.digital.V1StocksImportRequest.builder()
        .stocks(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.digital.V1StocksImportResponse response = client.seller().digitalApi().stocksImport(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.digital.V1StocksImportRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `stocks` | `stocks` | List<io.github.syttz.ozon4j.model.digital.StocksImportRequestItemStock> |  | 剩余物数据. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.digital.V1StocksImportResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

