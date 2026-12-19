# CategoryAPI（类目属性与特征）

> 类目属性与特征：该服务共 **5** 个接口。
> Java 访问器：`client.seller().categoryAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/description-category/tree`](#商品类型和类型的树) | 商品类型和类型的树 |
| `POST` | [`/v1/description-category/attribute`](#类目的特性列表) | 类目的特性列表 |
| `POST` | [`/v1/description-category/attribute/values`](#标志值指南) | 标志值指南 |
| `POST` | [`/v1/description-category/attribute/values/search`](#根据描述的参考值搜索) | 根据描述的参考值搜索 |
| `POST` | [`/v1/product/placement-zone/info`](#在交付前获得-sku-货物放置区) | 在交付前获得 SKU 货物放置区 |

---

## 商品类型和类型的树

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/tree` |
| OperationId | `DescriptionCategoryAPI_GetTree` |
| 服务 | `CategoryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest request = io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest.builder()
        .language(LanguageLanguage.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.categoryapi.V1GetTreeResponse response = client.seller().categoryAPIApi().getTree(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `language` | `language` | io.github.syttz.ozon4j.model.categoryapi.LanguageLanguage |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.categoryapi.V1GetTreeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 类目的特性列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/attribute` |
| OperationId | `DescriptionCategoryAPI_GetAttributes` |
| 服务 | `CategoryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesRequest request = io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesRequest.builder()
        .description_category_id(123L)
        .language(LanguageLanguage.builder().build())
        .type_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesResponse response = client.seller().categoryAPIApi().getAttributes(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `description_category_id` | `description_category_id` | Long | 是 | 类目标识符.可以使用 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取. |
| `language` | `language` | io.github.syttz.ozon4j.model.categoryapi.LanguageLanguage |  |  |
| `type_id` | `type_id` | Long | 是 | 商品类型标识符.可以使用 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree) 来获取. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 标志值指南

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/attribute/values` |
| OperationId | `DescriptionCategoryAPI_GetAttributeValues` |
| 服务 | `CategoryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesRequest request = io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesRequest.builder()
        .attribute_id(123L)
        .description_category_id(123L)
        .language(LanguageLanguage.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesResponse response = client.seller().categoryAPIApi().getAttributeValues(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `attribute_id` | `attribute_id` | Long | 是 | 描述标识符.可以使用 [/v1/description-category/attribute](#operation/DescriptionCategoryAPI_GetAttributes) 来获得. |
| `description_category_id` | `description_category_id` | Long | 是 | 类目标识符.可以使用 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取. |
| `language` | `language` | io.github.syttz.ozon4j.model.categoryapi.LanguageLanguage |  |  |
| `last_value_id` | `last_value_id` | Long |  | 如果`last_value_id`  10,则答案将由第十一开始的指南. |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多2000, - 最少1. |
| `type_id` | `type_id` | Long | 是 | 商品类型标识符.可以使用 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree) 来获取. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 根据描述的参考值搜索

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/description-category/attribute/values/search` |
| OperationId | `DescriptionCategoryAPI_SearchAttributeValues` |
| 服务 | `CategoryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesRequest request = io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesRequest.builder()
        .attribute_id(123L)
        .description_category_id(123L)
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesResponse response = client.seller().categoryAPIApi().searchAttributeValues(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `attribute_id` | `attribute_id` | Long | 是 | 描述标识符.可以使用 [/v1/description-category/attribute](#operation/DescriptionCategoryAPI_GetAttributes) 来获得. |
| `description_category_id` | `description_category_id` | Long | 是 | 类目标识符.可以使用 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取. |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多100, - 最少1. |
| `type_id` | `type_id` | Long | 是 | 商品类型标识符.可以使用 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree) 来获取. |
| `value` | `value` | String | 是 | 系统将搜索的值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 在交付前获得 SKU 货物放置区

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/placement-zone/info` |
| OperationId | `ProductAPI_GetProductPlacementZoneInfo` |
| 服务 | `CategoryAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoRequest request = io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoResponse response = client.seller().categoryAPIApi().getProductPlacementZoneInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符列表 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

