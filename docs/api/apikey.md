# APIkey（API 密钥）

> API 密钥：该服务共 **1** 个接口。
> Java 访问器：`client.seller().apIkeyApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/roles`](#获取api关键中的角色和方法列表) | 获取API关键中的角色和方法列表 |

---

## 获取API关键中的角色和方法列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/roles` |
| OperationId | `AccessAPI_RolesByToken` |
| 服务 | `APIkey` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.apikey.V1RolesByTokenResponse response = client.seller().apIkeyApi().rolesByToken();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.apikey.V1RolesByTokenResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

