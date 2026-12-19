# ChatAPI（买家聊天）

> 买家聊天：该服务共 **3** 个接口。
> Java 访问器：`client.seller().chatAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/chat/send/file`](#发送文件) | 发送文件 |
| `POST` | [`/v3/chat/list`](#聊天列表) | 聊天列表 |
| `POST` | [`/v3/chat/history`](#聊天的历史) | 聊天的历史 |

---

## 发送文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/chat/send/file` |
| OperationId | `ChatAPI_ChatSendFile` |
| 服务 | `ChatAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileRequest request = io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileRequest.builder()
        .base64_content("示例值")
        .chat_id("示例值")
        .name("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileResponse response = client.seller().chatAPIApi().chatSendFile(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `base64_content` | `base64_content` | String | 是 | 文件是以 base64为形式的. |
| `chat_id` | `chat_id` | String | 是 | 聊天的标识符. |
| `name` | `name` | String | 是 | 扩展文件的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 聊天列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/chat/list` |
| OperationId | `ChatAPI_ChatListV3` |
| 服务 | `ChatAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.chatapi.V3ChatList request = io.github.syttz.ozon4j.model.chatapi.V3ChatList.builder()
        .filter(V3ChatListRequestFilter.builder().build())
        .limit(123L)
        .cursor("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.chatapi.V3ChatListResponse response = client.seller().chatAPIApi().chatListV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.chatapi.V3ChatList`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.chatapi.V3ChatListRequestFilter |  |  |
| `limit` | `limit` | Long | 是 | 答案中的值数量.默认值是30. 最长值是100. |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.chatapi.V3ChatListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 聊天的历史

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v3/chat/history` |
| OperationId | `ChatAPI_ChatHistoryV3` |
| 服务 | `ChatAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryRequest request = io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryRequest.builder()
        .chat_id("示例值")
        .direction("示例值")
        .filter(ChatHistoryRequestFilter.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryResponse response = client.seller().chatAPIApi().chatHistoryV3(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `chat_id` | `chat_id` | String | 是 | 聊天的标识符. |
| `direction` | `direction` | String |  | 信息分类的方向: - `Forward` 从旧到新. - `Backward` 从新到旧.默认值  `Backward`. 信息的数量可以设置在 `limit` 参数. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.chatapi.ChatHistoryRequestFilter |  |  |
| `from_message_id` | `from_message_id` | Long |  | 默认的消息标识符是`from_message_id`. 如果 `direction = Forward`. |
| `limit` | `limit` | Long |  | 答案中的消息数量.默认的值为50. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

