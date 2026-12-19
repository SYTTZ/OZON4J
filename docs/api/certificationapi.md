# CertificationAPI（商品质量证书）

> 商品质量证书：该服务共 **19** 个接口。
> Java 访问器：`client.seller().certificationAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `GET` | [`/v1/product/certificate/accordance-types`](#符合要求类型的列表-1版本) | 符合要求类型的列表 (1版本) |
| `GET` | [`/v2/product/certificate/accordance-types/list`](#符合要求类型的列表-2-版本) | 符合要求类型的列表 (2 版本) |
| `GET` | [`/v1/product/certificate/types`](#文件类型的指南) | 文件类型的指南 |
| `POST` | [`/v2/product/certification/list`](#认证类目的列表) | 认证类目的列表 |
| `POST` | [`/v1/product/certification/list`](#认证类目的列表) | 认证类目的列表 |
| `POST` | [`/v2/product/certification/options`](#获取创建质量证书的参数) | 获取创建质量证书的参数 |
| `POST` | [`/v2/product/certification/params`](#获得创建质量证书的强制性参数) | 获得创建质量证书的强制性参数 |
| `POST` | [`/v1/product/certificate/create`](#添加商品证书) | 添加商品证书 |
| `POST` | [`/v2/product/certificate/create`](#创建质量证书) | 创建质量证书 |
| `POST` | [`/v1/product/certificate/bind`](#绑定证书到商品) | 绑定证书到商品 |
| `POST` | [`/v1/product/certificate/delete`](#删除证书) | 删除证书 |
| `POST` | [`/v1/product/certificate/info`](#证书信息) | 证书信息 |
| `POST` | [`/v1/product/certificate/list`](#证书列表) | 证书列表 |
| `POST` | [`/v1/product/certificate/product_status/list`](#商品可能的地位列表) | 商品可能的地位列表 |
| `POST` | [`/v2/product/certificate/products/list`](#获取与证书相关的商品列表) | 获取与证书相关的商品列表 |
| `POST` | [`/v1/product/certificate/products/list`](#附带证书的商品列表) | 附带证书的商品列表 |
| `POST` | [`/v1/product/certificate/unbind`](#解除证书的关键) | 解除证书的关键 |
| `POST` | [`/v1/product/certificate/rejection_reasons/list`](#证书拒绝的可能原因) | 证书拒绝的可能原因 |
| `POST` | [`/v1/product/certificate/status/list`](#证书的可能地位) | 证书的可能地位 |

---

## 符合要求类型的列表 (1版本)

| 项 | 值 |
| --- | --- |
| 接口 | `GET /v1/product/certificate/accordance-types` |
| OperationId | `ProductAPI_ProductCertificateAccordanceTypes` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse response = client.seller().certificationAPIApi().productCertificateAccordanceTypes();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 符合要求类型的列表 (2 版本)

| 项 | 值 |
| --- | --- |
| 接口 | `GET /v2/product/certificate/accordance-types/list` |
| OperationId | `CertificateAccordanceTypes` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse response = client.seller().certificationAPIApi().certificateAccordanceTypes();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 文件类型的指南

| 项 | 值 |
| --- | --- |
| 接口 | `GET /v1/product/certificate/types` |
| OperationId | `ProductAPI_ProductCertificateTypes` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse response = client.seller().certificationAPIApi().productCertificateTypes();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 认证类目的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/certification/list` |
| OperationId | `ProductAPI_ProductCertificationList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListRequest request = io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListRequest.builder()
        .page(123L)
        .page_size(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListResponse response = client.seller().certificationAPIApi().productCertificationList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Long | 是 | 页面号码. |
| `page_size` | `page_size` | Long | 是 | 页面上的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 认证类目的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certification/list` |
| OperationId | `ProductAPI_V1ProductCertificationList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListRequest request = io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListRequest.builder()
        .page(123L)
        .page_size(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListResponse response = client.seller().certificationAPIApi().v1ProductCertificationList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Integer |  | 查询中返回的页面号码. |
| `page_size` | `page_size` | Integer |  | 页面上的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取创建质量证书的参数

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/certification/options` |
| OperationId | `ProductCertificateOptions` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse response = client.seller().certificationAPIApi().productCertificateOptions();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得创建质量证书的强制性参数

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/certification/params` |
| OperationId | `ProductCertificateParams` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequest request = io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequest.builder()
        .params(Certificationv2ProductCertificateParamsRequestParams.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse response = client.seller().certificationAPIApi().productCertificateParams(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `params` | `params` | io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequestParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 添加商品证书

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/create` |
| OperationId | `ProductAPI_ProductCertificateCreate` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
Object request = Object.builder()
        .files(List.of())
        .name("示例值")
        .number("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().certificationAPIApi().productCertificateCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`Object`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `files` | `files` | List<String> | 是 | 产品证书数组.可扩展的 jpg, jpeg, png, pdf. |
| `name` | `name` | String | 是 | 证书名称,最多是100个字符. |
| `number` | `number` | String | 是 | 证书号码,最多是100个字符. |
| `type_code` | `type_code` | Object | 是 | 证书类型. 为了获得可用的类型,请使用 [GET /v1/product/certificate/types]#operation/ProductAPI_ProductCertificateTypes). |
| `accordance_type_code` | `accordance_type_code` | Object |  | 符合要求的类型. 为了获得可用的类型,请使用 [GET /v1/product/certificate/accordance-types](#operation/ProductAPI_ProductCertificateAccorda... |
| `issue_date` | `issue_date` | OffsetDateTime | 是 | 证书有效期日期. |
| `expire_date` | `expire_date` | OffsetDateTime |  | 证书的有效期期. 免费证书可能是空的. 格式:`2021-04-30T11:31:26Z`. |

### 响应

返回类型：`OzonHttpClient.Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建质量证书

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/certificate/create` |
| OperationId | `ProductCertificateCreate` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequest request = io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequest.builder()
        .params(Certificationv2ProductCertificateCreateRequestParams.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse response = client.seller().certificationAPIApi().productCertificateCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `params` | `params` | io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequestParams |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 绑定证书到商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/bind` |
| OperationId | `ProductAPI_ProductCertificateBind` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateBindRequest request = io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateBindRequest.builder()
        .certificate_id(123L)
        .product_id(List.of())
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse response = client.seller().certificationAPIApi().productCertificateBind(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateBindRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_id` | `certificate_id` | Long | 是 | 文件的标识符,在它上传时被赋予. |
| `product_id` | `product_id` | List<Long> |  | 产品认证符的系列在Ozon系统中 `product_id`, |
| `skus` | `skus` | List<Long> |  | 产品标识符名单在Ozon  SKU系统中,该证书属于这些标识符. |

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

## 删除证书

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/delete` |
| OperationId | `CertificateDelete` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteRequest request = io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteRequest.builder()
        .certificate_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse response = client.seller().certificationAPIApi().certificateDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_id` | `certificate_id` | Integer | 是 | 证书的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 证书信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/info` |
| OperationId | `CertificateInfo` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoRequest request = io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoRequest.builder()
        .certificate_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse response = client.seller().certificationAPIApi().certificateInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_number` | `certificate_number` | String | 是 | 证书的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 证书列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/list` |
| OperationId | `CertificateList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListRequest request = io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListRequest.builder()
        .offer_id("示例值")
        .status("示例值")
        .type("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListResponse response = client.seller().certificationAPIApi().certificateList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `offer_id` | `offer_id` | String |  | 卖家系统中的商品标识符  标签与证书的关联. |
| `status` | `status` | String |  | 证书的状态. 如果需要特定的标识符书,请输入参数. |
| `type` | `type` | String |  | 证书类型. 如果需要特定类型的证书,请输入参数. |
| `page` | `page` | Integer | 是 | 列表的页面. 最少值为 1. |
| `page_size` | `page_size` | Integer | 是 | 页面上的物体数量. 值从1到1000. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 商品可能的地位列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/product_status/list` |
| OperationId | `ProductStatusList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse response = client.seller().certificationAPIApi().productStatusList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取与证书相关的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/certificate/products/list` |
| OperationId | `ProductCertificateProductsListV2` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Request request = io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Request.builder()
        .certificate_id(123L)
        .filter(Certificationv2ProductCertificateProductsListV2RequestFilter.builder().build())
        .last_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response response = client.seller().certificationAPIApi().productCertificateProductsListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_id` | `certificate_id` | Integer | 是 | 通过 [/v1/product/certificate/list]#operation/CertificateList来获得证书的身份. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2RequestFilter |  |  |
| `last_id` | `last_id` | Long |  | 在页面上最后值的标识符. 在第一个查询时,请空置这个字段. |
| `limit` | `limit` | Long | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 附带证书的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/products/list` |
| OperationId | `CertificateProductsList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListRequest request = io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListRequest.builder()
        .certificate_id(123L)
        .last_id(123L)
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse response = client.seller().certificationAPIApi().certificateProductsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_id` | `certificate_id` | Integer | 是 | 证书的标识符. |
| `last_id` | `last_id` | Long |  | 在页面上最后值的标识符. 在第一个查询时,请空置这个字段. |
| `limit` | `limit` | Long |  | 页面上的值数量. |
| `product_status_code` | `product_status_code` | String |  | 检查状态,在与证书联系时. |
| `page` | `page` | Integer |  | 列表的页面号码. 最少值为 1. |
| `page_size` | `page_size` | Integer |  | 页面上的物体数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 解除证书的关键

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/unbind` |
| OperationId | `CertificateUnbind` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindRequest request = io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindRequest.builder()
        .certificate_id(123L)
        .product_id(List.of())
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse response = client.seller().certificationAPIApi().certificateUnbind(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `certificate_id` | `certificate_id` | Integer | 是 | 证书的标识符. |
| `product_id` | `product_id` | List<Long> |  | 需要与证书分开的 Ozon  `product_id`系统的商品标识符列表. |
| `skus` | `skus` | List<Long> |  | 需要与证书分开的Ozon  SKU系统商品标识符列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 证书拒绝的可能原因

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/rejection_reasons/list` |
| OperationId | `RejectionReasonsList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse response = client.seller().certificationAPIApi().rejectionReasonsList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 证书的可能地位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/certificate/status/list` |
| OperationId | `CertificateStatusList` |
| 服务 | `CertificationAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse response = client.seller().certificationAPIApi().certificateStatusList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

