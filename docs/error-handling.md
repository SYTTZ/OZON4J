# 错误处理与重试

## 异常体系

所有 API 方法都声明受检异常，编译器强制处理：

```java
public V1SellerInfoResponse sellerInfo() throws OzonErrorException, IOException;
```

| 类型 | 含义 |
| --- | --- |
| `OzonErrorException` | 业务错误 / HTTP 错误 / 网络错误（绝大多数情况） |
| `IOException` | 底层 IO 异常（少数未被包装的情况） |

## OzonErrorException

```java
try {
    client.productApiApi().importProducts(request);
} catch (OzonErrorException e) {
    int httpStatus = e.getHttpStatus();                  // HTTP 状态码
    OzonError error = e.getError();                      // 错误详情
    OzonErrorCode code = error.getErrorCode();           // 语义化错误码
    String message = error.getMessage();                 // 服务端消息

    if (error.isTransportError()) {
        // 网络层错误（连接失败、超时），不是业务错误
    }
}
```

`OzonError` 字段：

| 字段 | 说明 |
| --- | --- |
| `httpStatus` | HTTP 状态码；网络错误时为 0 |
| `code` | 数字错误码；服务端返回字符串时为 -1 |
| `codeName` | 字符串错误码，如 `RESOURCE_EXHAUSTED` |
| `message` | 错误消息 |
| `details` | 详情列表 |
| `transportError` | 是否为网络层错误 |

## 错误码

Ozon 使用 gRPC 标准码。`code` 字段可能是数字（`3`）也可能是字符串（`"INVALID_ARGUMENT"`），SDK 两种都能识别。

| 错误码 | code | 说明 | `isRetryable()` |
| --- | ---: | --- | :---: |
| `CANCELLED` | 1 | 调用方主动取消 | ✗ |
| `UNKNOWN` | 2 | 服务端未知错误 | ✗ |
| `INVALID_ARGUMENT` | 3 | 参数错误 | ✗ |
| `DEADLINE_EXCEEDED` | 4 | 请求超时 | **✓** |
| `NOT_FOUND` | 5 | 资源不存在 | ✗ |
| `ALREADY_EXISTS` | 6 | 资源已存在 | ✗ |
| `PERMISSION_DENIED` | 7 | Api-Key 没有该方法的权限 | ✗ |
| `RESOURCE_EXHAUSTED` | 8 | 超出配额 / 限流 | **✓** |
| `FAILED_PRECONDITION` | 9 | 状态不满足操作条件 | ✗ |
| `ABORTED` | 10 | 并发冲突 | **✓** |
| `OUT_OF_RANGE` | 11 | 参数超出范围 | ✗ |
| `UNIMPLEMENTED` | 12 | 服务端未实现 | ✗ |
| `INTERNAL` | 13 | 服务端内部错误 | ✗ |
| `UNAVAILABLE` | 14 | 服务暂不可用 | **✓** |
| `DATA_LOSS` | 15 | 数据丢失 | ✗ |
| `UNAUTHENTICATED` | 16 | Client-Id / Api-Key 无效 | ✗ |

```java
switch (e.getError().getErrorCode()) {
    case RESOURCE_EXHAUSTED -> Thread.sleep(60_000);
    case UNAUTHENTICATED   -> alert("凭据失效");
    default                -> log.error("调用失败", e);
}
```

> HTTP 状态码用 `e.getHttpStatus()`，业务错误码用 `e.getError().getErrorCode()`，两者独立。

## 自动重试

`max-retries > 0` 时，遇到 **429 / 5xx** 自动重试，指数退避：

```yaml
ozon:
  max-retries: 3          # 最多重试 3 次（总共最多 4 次请求）
  retry-base-millis: 500  # 退避 500ms, 1s, 2s
```

运行时调整：

```java
client.setMaxRetryTimes(3);
client.setRetrySleepMillis(500);
```

**只对以下情况重试**：HTTP 429、HTTP 5xx、网络错误（`isTransportError()`）。
业务错误（400/401/403/404）不重试。

> 各 HTTP 实现都已关闭底层库自带的重试（如 Apache 的 `disableAutomaticRetries`），
> 避免与 SDK 的重试叠加。

## 手动重试

需要更复杂的策略时，关掉自动重试自己控制：

```java
int attempts = 0;
while (true) {
    try {
        return client.fbsApi().getFbsPostingUnfulfilledList(request);
    } catch (OzonErrorException e) {
        if (!e.getError().getErrorCode().isRetryable() || ++attempts >= 3) {
            throw e;
        }
        Thread.sleep((long) Math.pow(2, attempts) * 500);
    }
}
```
