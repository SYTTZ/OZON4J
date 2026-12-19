# BarcodeAPI（商品条码）

> 商品条码：该服务共 **3** 个接口。
> Java 访问器：`client.seller().barcodeAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/barcode/add`](#将条码绑定到商品上) | 将条码绑定到商品上 |
| `POST` | [`/v1/barcode/delete`](#关闭该条码) | 关闭该条码 |
| `POST` | [`/v1/barcode/generate`](#创建一个商品的条码) | 创建一个商品的条码 |

---

## 将条码绑定到商品上

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/barcode/add` |
| OperationId | `add-barcode` |
| 服务 | `BarcodeAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeRequest request = io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeRequest.builder()
        .barcodes(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeResponse response = client.seller().barcodeAPIApi().add-barcode(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `barcodes` | `barcodes` | List<io.github.syttz.ozon4j.model.barcodeapi.V1Barcode> | 是 | 列出了条码和商品. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 关闭该条码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/barcode/delete` |
| OperationId | `BarcodeDelete` |
| 服务 | `BarcodeAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest request = io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest.builder()
        .barcodes(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse response = client.seller().barcodeAPIApi().barcodeDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `barcodes` | `barcodes` | List<io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequestBarcodes> | 是 | 一个需要解锁的行码和商品. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建一个商品的条码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/barcode/generate` |
| OperationId | `generate-barcode` |
| 服务 | `BarcodeAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest request = io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest.builder()
        .product_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse response = client.seller().barcodeAPIApi().generate-barcode(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_ids` | `product_ids` | List<Long> | 是 | 需要创建条码的商品标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

