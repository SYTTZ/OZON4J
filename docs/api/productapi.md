# ProductAPI（商品上传与更新）

> 商品上传与更新：该服务共 **20** 个接口。
> Java 访问器：`client.seller().productAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v3/product/import`](#创建或更新商品) | 创建或更新商品 |
| `POST` | [`/v1/product/import/info`](#了解添加或更新商品的状态) | 了解添加或更新商品的状态 |
| `POST` | [`/v1/product/import-by-sku`](#根据-sku-创建商品) | 根据 SKU 创建商品 |
| `POST` | [`/v1/product/attributes/update`](#更新商品的特征) | 更新商品的特征 |
| `POST` | [`/v1/product/pictures/import`](#装载或更新商品图像) | 装载或更新商品图像 |
| `POST` | [`/v2/product/pictures/import`](#装载或更新商品图像) | 装载或更新商品图像 |
| `POST` | [`/v3/product/list`](#商品列表) | 商品列表 |
| `POST` | [`/v1/product/rating-by-sku`](#获取商品内容评级) | 获取商品内容评级 |
| `POST` | [`/v3/product/info/list`](#获取标识符的商品信息) | 获取标识符的商品信息 |
| `POST` | [`/v4/product/info/attributes`](#获取商品的特征描述) | 获取商品的特征描述 |
| `POST` | [`/v1/product/info/description`](#获取商品描述) | 获取商品描述 |
| `POST` | [`/v4/product/info/limit`](#产品种类-创建和更新的限制) | 产品种类,创建和更新的限制 |
| `POST` | [`/v1/product/update/offer-id`](#改变卖家系统中的商品条款) | 改变卖家系统中的商品条款 |
| `POST` | [`/v1/product/archive`](#将货物转移到档案馆) | 将货物转移到档案馆 |
| `POST` | [`/v1/product/unarchive`](#从档案中恢复商品) | 从档案中恢复商品 |
| `POST` | [`/v2/products/delete`](#删除没有-sku-的商品) | 删除没有 SKU 的商品 |
| `POST` | [`/v1/product/info/subscription`](#签订商品的用户数量) | 签订商品的用户数量 |
| `POST` | [`/v1/product/related-sku/get`](#获取相关的-sku) | 获取相关的 SKU |
| `POST` | [`/v2/product/pictures/info`](#获取商品的图像) | 获取商品的图像 |
| `POST` | [`/v1/product/info/wrong-volume`](#没有正确的染物物品列表) | 没有正确的染物物品列表 |

---

## 创建或更新商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/product/import` |
| OperationId | `ProductAPI_ImportProductsV3` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequest request = io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequest.builder()
        .items(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V3ImportProductsResponse response = client.seller().productAPIApi().importProductsV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `items` | `items` | List<io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequestItem> |  | 数据集. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V3ImportProductsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 了解添加或更新商品的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/import/info` |
| OperationId | `ProductAPI_GetImportProductsInfo` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoRequest request = io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoRequest.builder()
        .task_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoResponse response = client.seller().productAPIApi().getImportProductsInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `task_id` | `task_id` | Long | 是 | 进口产品任务代码可以通过 [/v3/product/import]#operation/ProductAPI_ImportProductsV3获取. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 根据 SKU 创建商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/import-by-sku` |
| OperationId | `ProductAPI_ImportProductsBySKU` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKURequest request = io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKURequest.builder()
        .items(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKUResponse response = client.seller().productAPIApi().importProductsBySKU(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKURequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `items` | `items` | List<io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKURequestItem> |  | 商品信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKUResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 更新商品的特征

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/attributes/update` |
| OperationId | `ProductAPI_ProductUpdateAttributes` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesRequest request = io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesRequest.builder()
        .items("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesResponse response = client.seller().productAPIApi().productUpdateAttributes(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `items` | `items` | List<io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesRequestItem> |  | 需要更新的商品和特性. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 装载或更新商品图像

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/pictures/import` |
| OperationId | `ProductAPI_ProductImportPictures` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.Productv1ProductImportPicturesRequest request = io.github.syttz.ozon4j.model.productapi.Productv1ProductImportPicturesRequest.builder()
        .color_image("示例值")
        .images("示例值")
        .product_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.Productv1ProductInfoPicturesResponse response = client.seller().productAPIApi().productImportPictures(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.Productv1ProductImportPicturesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `color_image` | `color_image` | String |  | 广告颜色. |
| `images` | `images` | List<String> |  | 图像链接.图像在图像组中排列在网站上排列的顺序.图像组中的第一个图像将是主. |
| `product_id` | `product_id` | Long | 是 | 产品标识符在Ozon系统中  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.Productv1ProductInfoPicturesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 装载或更新商品图像

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/pictures/import` |
| OperationId | `ProductImportPicturesV2` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.Productv2ProductImportPicturesV2Request request = io.github.syttz.ozon4j.model.productapi.Productv2ProductImportPicturesV2Request.builder()
        .items(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.Productv2ProductInfoPicturesV2Response response = client.seller().productAPIApi().productImportPicturesV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.Productv2ProductImportPicturesV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `items` | `items` | List<io.github.syttz.ozon4j.model.productapi.Productv2ProductImportPicturesV2RequestItem> |  | 商品信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.Productv2ProductInfoPicturesV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/product/list` |
| OperationId | `ProductAPI_GetProductList` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest request = io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest.builder()
        .filter(Productv3GetProductListRequestFilter.builder().build())
        .last_id("示例值")
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.Productv3GetProductListResponse response = client.seller().productAPIApi().getProductList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequestFilter |  |  |
| `last_id` | `last_id` | String |  | 页面上最后值的识别符. 在第一个查询时,请空置这个字段. |
| `limit` | `limit` | Long |  | 页面上的值数量. 最少是1,最多是1000. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.Productv3GetProductListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取商品内容评级

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/rating-by-sku` |
| OperationId | `ProductAPI_GetProductRatingBySku` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuRequest request = io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuRequest.builder()
        .skus("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuResponse response = client.seller().productAPIApi().getProductRatingBySku(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 需要返回内容评级的 Ozon  SKU 系统的商品标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取标识符的商品信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/product/info/list` |
| OperationId | `ProductAPI_GetProductInfoList` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListRequest request = io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListRequest.builder()
        .offer_id(List.of())
        .product_id(List.of())
        .sku(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListResponse response = client.seller().productAPIApi().getProductInfoList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `offer_id` | `offer_id` | List<String> |  | 卖家系统中的商品标识符 |
| `product_id` | `product_id` | List<Long> |  | 产品标识符在Ozon系统中  `product_id`. |
| `sku` | `sku` | List<Long> |  | 在 Ozon  SKU 系统中的商品标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取商品的特征描述

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/product/info/attributes` |
| OperationId | `ProductAPI_GetProductAttributesV4` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Request request = io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Request.builder()
        .filter(Productv4Filter.builder().build())
        .last_id("示例值")
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Response response = client.seller().productAPIApi().getProductAttributesV4(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.productapi.Productv4Filter |  |  |
| `last_id` | `last_id` | String |  | 页面上最后值标识符. 完成第一个查询时,请将这个字段空置. |
| `limit` | `limit` | Integer |  | 页面上的值数量. |
| `sort_by` | `sort_by` | String |  | 根据该标准进行分类: - ZX100XZZ 在Ozon系统中的商品标识符分类; - `offer_id` 按商品条目分类; - `id` 按商品标识符分类; - `title` 按商品名称分类. |
| `sort_dir` | `sort_dir` | String |  | 排序方向: - 随着增长的`asc`,随着减少的`desc`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取商品描述

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/description` |
| OperationId | `ProductAPI_GetProductInfoDescription` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionRequest request = io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionRequest.builder()
        .offer_id("示例值")
        .product_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionResponse response = client.seller().productAPIApi().getProductInfoDescription(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `offer_id` | `offer_id` | String |  | 卖家系统中的商品标识符 |
| `product_id` | `product_id` | Long |  | 产品标识符在Ozon系统中  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 产品种类,创建和更新的限制

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/product/info/limit` |
| OperationId | `ProductAPI_GetUploadQuota` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.productapi.V4GetUploadQuotaResponse response = client.seller().productAPIApi().getUploadQuota();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V4GetUploadQuotaResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 改变卖家系统中的商品条款

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/update/offer-id` |
| OperationId | `ProductAPI_ProductUpdateOfferID` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdRequest request = io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdRequest.builder()
        .update_offer_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdResponse response = client.seller().productAPIApi().productUpdateOfferID(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `update_offer_id` | `update_offer_id` | List<io.github.syttz.ozon4j.model.productapi.ProductUpdateOfferIdRequestUpdateOfferId> | 是 | 单词的新和旧含义的对列列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 将货物转移到档案馆

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/archive` |
| OperationId | `ProductAPI_ProductArchive` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.ProductProductArchiveRequest request = io.github.syttz.ozon4j.model.productapi.ProductProductArchiveRequest.builder()
        .product_id(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse response = client.seller().productAPIApi().productArchive(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.ProductProductArchiveRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 产品标识符列表在Ozon `product_id`系统中. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 从档案中恢复商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/unarchive` |
| OperationId | `ProductAPI_ProductUnarchive` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.ProductProductUnarchiveRequest request = io.github.syttz.ozon4j.model.productapi.ProductProductUnarchiveRequest.builder()
        .product_id(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse response = client.seller().productAPIApi().productUnarchive(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.ProductProductUnarchiveRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 产品标识符列表在Ozon系统中  `product_id`.您可以一次转移到100个标识符.每天可以从档案中恢复自动存档的最多100个产品. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 429 |  |
| 500 |  |

---

## 删除没有 SKU 的商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/products/delete` |
| OperationId | `ProductAPI_DeleteProducts` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsRequest request = io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsRequest.builder()
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsResponse response = client.seller().productAPIApi().deleteProducts(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `products` | `products` | List<io.github.syttz.ozon4j.model.productapi.DeleteProductsRequestProduct> | 是 | 产品标识符在Ozon系统中  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 签订商品的用户数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/subscription` |
| OperationId | `ProductAPI_GetProductInfoSubscription` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionRequest request = io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionResponse response = client.seller().productAPIApi().getProductInfoSubscription(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 标签名单, Ozon 系统中的商品标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取相关的 SKU

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/related-sku/get` |
| OperationId | `ProductAPI_ProductGetRelatedSKU` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKURequest request = io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKURequest.builder()
        .sku("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKUResponse response = client.seller().productAPIApi().productGetRelatedSKU(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKURequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `sku` | `sku` | List<Long> | 是 | 标签名单. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKUResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取商品的图像

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/pictures/info` |
| OperationId | `ProductAPI_ProductInfoPicturesV2` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesRequest request = io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesRequest.builder()
        .product_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesResponse response = client.seller().productAPIApi().productInfoPicturesV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 标识符名单在 Ozon 系统中的商品标识符名单 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 没有正确的染物物品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/wrong-volume` |
| OperationId | `ProductAPI_ProductInfoWrongVolume` |
| 服务 | `ProductAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeRequest request = io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeRequest.builder()
        .cursor("示例值")
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeResponse response = client.seller().productAPIApi().productInfoWrongVolume(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 答案中最多的元素. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

