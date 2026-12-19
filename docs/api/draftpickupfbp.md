# DraftPickupFBP（FBP Pick-up 草稿）

> FBP Pick-up 草稿：该服务共 **5** 个接口。
> Java 访问器：`client.seller().draftPickupFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/draft/pick-up/create`](#制作取货申请的图案) | 制作取货申请的图案 |
| `POST` | [`/v1/fbp/draft/pick-up/delete`](#取消取货申请的图案) | 取消取货申请的图案 |
| `POST` | [`/v1/fbp/draft/pick-up/dlv/edit`](#改变接送申请的图案) | 改变接送申请的图案 |
| `POST` | [`/v1/fbp/draft/pick-up/product/validate`](#验证供应接货物清单) | 验证供应接货物清单 |
| `POST` | [`/v1/fbp/draft/pick-up/registrate`](#将图案转换为现行供应) | 将图案转换为现行供应 |

---

## 制作取货申请的图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/pick-up/create` |
| OperationId | `FbpAPI_FbpDraftPickupCreate` |
| 服务 | `DraftPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest request = io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest.builder()
        .bundle_id("示例值")
        .delivery_details(V1FbpDraftPickupCreateRequestDeliveryDetails.builder().build())
        .package_units_count(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse response = client.seller().draftPickupFBPApi().fbpDraftPickupCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 供应组件的标识符. |
| `delivery_details` | `delivery_details` | io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequestDeliveryDetails | 是 |  |
| `package_units_count` | `package_units_count` | Integer | 是 | 货物量. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 取消取货申请的图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/pick-up/delete` |
| OperationId | `FbpAPI_FbpDraftPickUpDelete` |
| 服务 | `DraftPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest request = io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse response = client.seller().draftPickupFBPApi().fbpDraftPickUpDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 改变接送申请的图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/pick-up/dlv/edit` |
| OperationId | `FbpAPI_FbpDraftPickupDlvEdit` |
| 服务 | `DraftPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest request = io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest.builder()
        .pickup_details(V1FbpDraftPickupDlvEditRequestDeliveryDetails.builder().build())
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse response = client.seller().draftPickupFBPApi().fbpDraftPickupDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `pickup_details` | `pickup_details` | io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequestDeliveryDetails | 是 |  |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 验证供应接货物清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/pick-up/product/validate` |
| OperationId | `FbpAPI_FbpDraftPickUpProductValidate` |
| 服务 | `DraftPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest request = io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest.builder()
        .skus(List.of())
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse response = client.seller().draftPickupFBPApi().fbpDraftPickUpProductValidate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequestSkuItem> | 是 | 商品标识符列表  SKU. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将图案转换为现行供应

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/pick-up/registrate` |
| OperationId | `FbpDraftPickUpRegistrate` |
| 服务 | `DraftPickupFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest request = io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse response = client.seller().draftPickupFBPApi().fbpDraftPickUpRegistrate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

