# SellerInfo（卖家信息）

> 卖家信息：该服务共 **2** 个接口。
> Java 访问器：`client.seller().sellerInfoApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/seller/info`](#卖家办公室的信息) | 卖家办公室的信息 |
| `POST` | [`/v1/seller/ozon-logistics/info`](#关于连接ozon的信息) | 关于连接Ozon的信息 |

---

## 卖家办公室的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller/info` |
| OperationId | `SellerAPI_SellerInfo` |
| 服务 | `SellerInfo` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.sellerinfo.V1SellerInfoResponse response = client.seller().sellerInfoApi().sellerInfo();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerinfo.V1SellerInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 关于连接Ozon的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller/ozon-logistics/info` |
| OperationId | `SellerAPI_SellerOzonLogisticsInfo` |
| 服务 | `SellerInfo` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.sellerinfo.V1SellerOzonLogisticsInfoResponse response = client.seller().sellerInfoApi().sellerOzonLogisticsInfo();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerinfo.V1SellerOzonLogisticsInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

