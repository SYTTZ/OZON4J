# 常见用法

## 时间字段

Ozon 所有时间都是 **UTC**（以 `Z` 结尾）。模型字段类型是 `OffsetDateTime`，纯日期是 `LocalDate`。

```java
// 直接构造 UTC
OffsetDateTime t = OffsetDateTime.parse("2026-01-15T10:00:00Z");

// 从北京时间转换
OffsetDateTime t = OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8))
        .withOffsetSameInstant(ZoneOffset.UTC);        // -> 2026-01-15T10:00Z

// 转回本地展示
ZonedDateTime local = t.atZoneSameInstant(ZoneId.of("Asia/Shanghai"));

// 纯日期
LocalDate d = LocalDate.parse("2026-01-15");
```

`number` 类型的日期都会自动按 UTC 处理，生成的 Javadoc 里每个时间字段都有构造示例。

## 列表分页

不同接口的分页方式不同，**SDK 不自动遍历**。

### offset 分页

```java
long offset = 0;
long pageSize = 1000;

while (true) {
    var response = client.fbsApi().getFbsPostingUnfulfilledList(
            Postingv3GetFbsPostingUnfulfilledListRequest.builder()
                    .filter(Postingv3GetFbsPostingUnfulfilledListRequestFilter.builder()
                            .cutoffFrom(OffsetDateTime.now(ZoneOffset.UTC).minusDays(30))
                            .build())
                    .limit(pageSize)
                    .offset(offset)
                    .build());

    var result = response.getResult();
    process(result.getPostings());

    offset += pageSize;
    if (offset >= result.getCount()) {
        break;
    }
}
```

### cursor 分页

```java
String cursor = null;
do {
    var response = client.fbsApi().postingFbsUnfulfilledList(
            Postingv4PostingFbsUnfulfilledListRequest.builder()
                    .filter(filter)
                    .limit(1000L)
                    .cursor(cursor)            // 第一页传 null
                    .build());

    process(response.getPostings());           // V4 的字段直接在顶层，没有 getResult()
    cursor = response.getCursor();
} while (Boolean.TRUE.equals(response.getHasNext()));
```

具体用哪种以接口的请求字段为准，见 [接口文档](api/README.md)。

## 通用兜底

新接口还没生成时直接调用：

```java
// 强类型（自己定义响应类）
MyResponse r = client.post("/v1/some/new/api", request, MyResponse.class);

// 原始 JSON
String json = client.postRaw("/v1/some/new/api", request);

// 无响应体
client.post("/v1/some/action", request);
```

## 获取子 Service

```java
FbsApi fbs = client.fbsApi();        // 57 个访问器之一
// client.sellerInfoApi()、client.productAPIApi()、client.deliveryFBSApi() ...
```

完整列表见 [接口文档索引](api/README.md)。

## 特殊接口

| 情况 | 说明 |
| --- | --- |
| 2 个 multipart 上传接口 | 不支持生成方法，会抛 `UNSUPPORTED`；需用兜底自行构造 |
| 二进制响应（PDF/PNG） | 返回 Base64 `String`，自行 `Base64.getDecoder().decode()` |
| 无响应体的接口 | 返回 `OzonHttpClient.Empty` |
| 无请求参数的 POST | 自动发送 `{}` |

## 二进制下载示例

```java
String base64 = client.reportApiApi().reportInfo(request).getFile();
byte[] pdf = Base64.getDecoder().decode(base64);
Files.write(Path.of("report.pdf"), pdf);
```
