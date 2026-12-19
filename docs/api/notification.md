# Notification（通知）

> 通知：该服务共 **7** 个接口。
> Java 访问器：`client.seller().notificationApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/notification/set`](#连接通知的url) | 连接通知的URL |
| `POST` | [`/v1/notification/update`](#改变通知的url) | 改变通知的URL |
| `POST` | [`/v1/notification/delete`](#删除通知的url) | 删除通知的URL |
| `POST` | [`/v1/notification/check`](#检查通知的url) | 检查通知的URL |
| `POST` | [`/v1/notification/enable`](#启动或关闭-url-通知) | 启动或关闭 URL 通知 |
| `POST` | [`/v1/notification/list`](#获取连接的url信息) | 获取连接的URL信息 |
| `POST` | [`/v1/notification/push-type/list`](#获取按通知类型) | 获取按通知类型 |

---

## 连接通知的URL

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/set` |
| OperationId | `SetNotification` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1SetNotificationRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1SetNotificationRequest.builder()
        .types(List.of())
        .url("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().notificationApi().setNotification(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1SetNotificationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `types` | `types` | List<io.github.syttz.ozon4j.model.notification.Notificationv1SetNotificationRequestTypeEnum> | 是 | 通知类型: - `TYPE_NEW_MESSAGE` 聊天中新消息; - `TYPE_UPDATE_MESSAGE` 聊天中消息的变化; - `TYPE_MESSAGE_READ` 您的消息被买家或支持阅读; - `TYPE_CHAT... |
| `url` | `url` | String | 是 | 现在,我们可以找到一个. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 改变通知的URL

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/update` |
| OperationId | `UpdateNotification` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1UpdateNotificationRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1UpdateNotificationRequest.builder()
        .id(123L)
        .types(List.of())
        .url("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().notificationApi().updateNotification(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1UpdateNotificationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 查看一个 URL 标识符. |
| `types` | `types` | List<io.github.syttz.ozon4j.model.notification.Notificationv1UpdateNotificationRequestTypeEnum> |  | 通知类型: - `TYPE_NEW_MESSAGE` 聊天中新消息; - `TYPE_UPDATE_MESSAGE` 聊天中消息的变化; - `TYPE_MESSAGE_READ` 您的消息被买家或支持阅读; - `TYPE_CHAT... |
| `url` | `url` | String |  | 现在,我们要把它带到一个新的URL. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 删除通知的URL

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/delete` |
| OperationId | `DeleteNotification` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1DeleteNotificationRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1DeleteNotificationRequest.builder()
        .id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().notificationApi().deleteNotification(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1DeleteNotificationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 查看一个 URL 标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 检查通知的URL

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/check` |
| OperationId | `CheckNotification` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationRequest.builder()
        .url("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationResponse response = client.seller().notificationApi().checkNotification(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `url` | `url` | String | 是 | 现在,我们可以找到一个. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 启动或关闭 URL 通知

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/enable` |
| OperationId | `EnableNotification` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1EnableNotificationRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1EnableNotificationRequest.builder()
        .enabled(true)
        .id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().notificationApi().enableNotification(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1EnableNotificationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `enabled` | `enabled` | Boolean | 是 | 输入: - ZX100XZZ 启动通知; - ZX101XZZ 关闭通知. |
| `id` | `id` | Long | 是 | 查看一个 URL 标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取连接的URL信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/list` |
| OperationId | `NotificationList` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequest request = io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequest.builder()
        .availability_statuses(List.of())
        .limit(123L)
        .offset(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListResponse response = client.seller().notificationApi().notificationList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `availability_statuses` | `availability_statuses` | List<io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequestAvailabilityStatusEnum> |  | 访问 URL 信息: - `GREEN` 活跃; - `YELLOW` 不稳定; - `RED` 无法访问. |
| `limit` | `limit` | Long |  | 答案中的元素数量. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取按通知类型

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/notification/push-type/list` |
| OperationId | `GetNotificationPushTypeList` |
| 服务 | `Notification` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.notification.Notificationv1GetNotificationPushTypeListResponse response = client.seller().notificationApi().getNotificationPushTypeList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.notification.Notificationv1GetNotificationPushTypeListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

