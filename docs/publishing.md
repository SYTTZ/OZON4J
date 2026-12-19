# 发布到 Maven Central

本项目已配置好发布所需的全部 pom 内容，按下面的步骤操作即可发布到 [Maven Central](https://central.sonatype.com)。

> Sonatype 的旧 OSSRH 已于 **2025-06-30 关闭**，现在必须使用新的 **Central Portal**。

## 当前坐标

| 项 | 值 |
| --- | --- |
| groupId | `io.github.syttz` |
| 当前版本 | `0.2.4` |

### 为什么用 `io.github.syttz`

Sonatype 对 `io.github.<用户名>` 这类 namespace **自动验证**：用 GitHub 账号登录 Central Portal 时会直接授予，
无需 DNS 记录、无需建验证仓库。

> 旧的 `com.syt` 无法验证（除非拥有 `syt.com` 域名），因此已改用 `io.github.syttz`。

---

## 第 1 步：登录 Central Portal

打开 https://central.sonatype.com/ ，**用 GitHub 账号（SYTTZ）登录**。

登录后进入 **Namespaces**，应该能看到 `io.github.syttz` 已经是 **Verified** 状态。

如果没看到，点右上角头像 → **View Namespaces**，手动添加 `io.github.syttz`（用 GitHub 登录时会自动通过）。

## 第 2 步：生成 Portal 令牌

1. 右上角头像 → **View Account** → **Generate User Token**
2. 得到一对用户名/密码（只显示一次，请立即保存）

写入 `~/.m2/settings.xml`：

```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>（令牌用户名）</username>
      <password>（令牌密码）</password>
    </server>
  </servers>
</settings>
```

> `<id>` 必须是 `central`，与 pom 里的 `publishingServerId` 一致。

## 第 3 步：配置 GPG

Central 要求每个文件都有 GPG 签名。

### 生成密钥

```bash
gpg --gen-key
# 选 RSA and RSA，4096 bits，填真实姓名和邮箱，设置密码
```

### 查看密钥 ID

```bash
gpg --list-keys --keyid-format short
```

输出里 `rsa4096/ABCD1234` 中的 `ABCD1234` 就是 key id。

> 🔑 **密钥备份很重要**：私钥丢失后无法再发布新版本。见 [gpg-key-backup.md](gpg-key-backup.md)。

### 上传公钥（必须，否则发布会失败）

```bash
gpg --keyserver keyserver.ubuntu.com --send-keys ABCD1234
gpg --keyserver keys.openpgp.org --send-keys ABCD1234
```

验证能否取回：

```bash
gpg --keyserver keyserver.ubuntu.com --recv-keys ABCD1234
```

## 第 4 步：发布

```bash
cd /Users/s/Documents/project/ozon4j
mvn clean deploy -DskipTests
```

GPG 会弹出密码输入框。成功后输出：

```
[INFO] Deployment xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx has been validated.
[INFO] To finish publishing visit https://central.sonatype.com/publishing/deployments
```

## 第 5 步：确认发布

1. 打开 https://central.sonatype.com/publishing/deployments
2. 找到刚上传的 deployment，点击 **Publish**
3. 约 10~30 分钟后可在 https://repo1.maven.org/maven2/io/github/syttz/ 看到

## 发布状态

| 版本 | 发布日期 | 说明 | deploymentId |
| --- | --- | --- | --- |
| `0.1.0` | 2026-12-06 | 首次发布（含 HC4，5 种 HTTP 实现） | `e8629f8f-27d2-47a2-b3a4-eb74d959e5c2` |
| `0.2.0` | 2026-12-06 | 移除 Apache HC4（剩 4 种实现）；支持 multipart 上传；二进制响应改为 `byte[]` | `1ee7c99a-ae98-48e5-b8a7-675ae8b9eb29` |
| `0.2.1` | 2026-12-06 | 修复反引号内俄文枚举值未翻译（API 注释残留俄文） | `3c0f09ff-579a-40ea-ae75-cddb003bf1fe` |
| `0.2.2` | 2026-12-16 | 新增 LOTMI 与 5 种限流算法；枚举改名 OZON / APACHE_HTTP；测试改为真实环境 | `67e26611-e910-42f2-968c-d5247f1be6b9` |
| `0.2.3` | 2026-12-18 | 新增 Ozon Performance API（营销/广告）48 个接口 + OAuth2 自动令牌；starter 增加 `ozon.performance.*` 配置；修复自动配置注册文件包名 | `0a88cd67-a1b3-4580-a3a2-02a593b116a6` |
| `0.2.4` | 2026-12-19 | Performance 合并进 OzonClient 门面：`client.seller()` / `client.performance()` 子类型；旧 PerformanceClient 保留为 @Deprecated 兼容；starter 统一为单个 OzonClient | `9a2e6379-4371-400c-b62c-ec5b605c5722` |

> **Maven Central 的版本不可变**：已发布的版本无法覆盖或删除，
> 因此任何改动（包括删掉一个枚举常量）都必须发新版本。

已发布并可下载：
https://repo.maven.apache.org/maven2/io/github/syttz/

## 用户如何使用

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.4</version>
</dependency>
```

---

## 发布范围

| 模块 | 是否发布 | 产物 |
| --- | --- | --- |
| `ozon4j-parent` | ✅ | pom |
| `ozon4j-model` | ✅ | jar + sources + javadoc |
| `ozon4j-core` | ✅ | jar + sources + javadoc |
| `ozon4j-spring-boot-starter` | ✅ | jar + sources + javadoc |
| `ozon4j-test` | ✅ | jar + sources + javadoc |
| `ozon4j-generator` | ❌ | 内部工具，已在插件里 `excludeArtifacts` 排除 |

---

## 常见问题

### GPG 免交互（CI 环境）

```bash
mvn clean deploy -DskipTests \
    -Dgpg.passphrase=$GPG_PASSPHRASE \
    -Dgpg.useagent=false
```

### `Invalid signature` / `Missing signature`

公钥没上传到密钥服务器：

```bash
gpg --keyserver keyserver.ubuntu.com --send-keys <keyid>
```

### `namespace not found` / 403

- 没用 GitHub 账号登录 Central Portal
- 或 `io.github.syttz` 与你的 GitHub 用户名大小写不一致

### `already exists`

**Central 不允许覆盖已发布的版本**，必须升版本号。

### 先演练一遍，不上传

```bash
mvn clean deploy -DskipTests -Dgpg.skip=true \
    -Dcentral.skipPublishing=true
```

产物会生成到 `target/central-publishing/central-bundle.zip`（约 17 MB），
可以手动到 Portal 网页上传检查。

### 只想给团队内部用

不用发 Central，直接：

```bash
mvn clean install      # 装到本地 ~/.m2
```

或部署到公司 Nexus：

```xml
<distributionManagement>
    <repository>
        <id>nexus</id>
        <url>https://nexus.company.com/repository/maven-releases/</url>
    </repository>
</distributionManagement>
```

---

## pom 里已配置的内容

| 配置 | 作用 |
| --- | --- |
| `name` / `description` / `url` | Central 必需元信息 |
| `licenses`（MIT） | Central 必需 |
| `developers` | Central 必需 |
| `scm` | Central 必需 |
| `maven-source-plugin` | 生成 `-sources.jar` |
| `maven-javadoc-plugin` | 生成 `-javadoc.jar`（`doclint=none`，适应 2422 个生成类） |
| `maven-gpg-plugin` | 生成 `.asc` 签名 |
| `central-publishing-maven-plugin` | 打包并上传到 Portal |
