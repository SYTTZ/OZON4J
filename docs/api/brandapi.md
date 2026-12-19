# BrandAPI（品牌证书）

> 品牌证书：该服务共 **1** 个接口。
> Java 访问器：`client.seller().brandAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/brand/company-certification/list`](#认证品牌的列表) | 认证品牌的列表 |

---

## 认证品牌的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/brand/company-certification/list` |
| OperationId | `BrandAPI_BrandCompanyCertificationList` |
| 服务 | `BrandAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListRequest request = io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListRequest.builder()
        .page(123L)
        .page_size(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListResponse response = client.seller().brandAPIApi().brandCompanyCertificationList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Integer | 是 | 查询中返回的页面号码. |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

