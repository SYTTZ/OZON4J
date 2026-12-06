# 发布到 Maven Central

本项目已配置好发布所需的全部 pom 内容，按下面的步骤操作即可发布到 [Maven Central](https://central.sonatype.com)。

> Sonatype 的旧 OSSRH 已于 **2025-06-30 关闭**，现在必须使用新的 **Central Portal**。

## 前置条件

`mvn deploy` 之前必须先准备以下三项，否则会被 Central 拒绝：

| 要求 | 说明 |
| --- | --- |
| **namespace 验证** | groupId `com.syt` 需要验证归属 |
| **GPG 签名** | 每个文件都要有 `.asc` 签名 |
| **sources + javadoc jar** | pom 已配置，会自动生成 |

## 第 1 步：注册账号与 namespace

1. 打开 https://central.sonatype.com/ ，用 GitHub 账号登录
2. 进入 **Namespaces** → **Add Namespace**
3. 填入 `com.syt`，选择验证方式：

**方式 A：DNS 验证**（推荐，如果有 sy t.com 域名）
在你拥有的域名 DNS 里加一条 TXT 记录：

```
记录类型: TXT
主机记录: @
记录值:   （Portal 上显示的那串字符）
```

**方式 B：GitHub 仓库验证**（没有域名时）
创建一个临时公开仓库 `com.syt`，并要求包含指定字符串。验证通过后可以删除。

> ⚠️ **重要提醒**：`com.syt` 这个 groupId 只有在你能证明拥有 `syt.com` 时才能通过。
> 如果没有该域名，建议改成 `io.github.你的GitHub用户名`（GitHub 仓库验证）或 `com.gitee.你的用户名`。

## 第 2 步：生成 Portal 令牌

1. Central Portal → 右上角头像 → **View Account** → **Generate User Token**
2. 会得到类似这样的内容：

```xml
<server>
  <id>central</id>
  <username>abcdefg</username>
  <password>xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx</password>
</server>
```

3. 写入 `~/.m2/settings.xml`（`<id>` 必须是 `central`，与 pom 里的 `publishingServerId` 一致）：

```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>abcdefg</username>
      <password>xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx</password>
    </server>
  </servers>
</settings>
```

## 第 3 步：配置 GPG

### 生成密钥

```bash
gpg --gen-key
# 选择 RSA and RSA，4096 bits，填写姓名邮箱，设置密码
```

### 查看密钥 ID

```bash
gpg --list-keys --keyid-format short
```

输出里 `rsa4096/ABCD1234` 中的 `ABCD1234` 就是 key id。

### 上传公钥到密钥服务器

```bash
gpg --keyserver keyserver.ubuntu.com --send-keys ABCD1234
gpg --keyserver keys.openpgp.org --send-keys ABCD1234
```

> Central 通过公钥服务器验证签名，**必须上传**，否则发布会失败。

## 第 4 步：发布

```bash
# 一次发布全部模块
mvn clean deploy -DskipTests

# 跳过自动发布（上传后到 Portal 网页点 Publish）
mvn clean deploy -DskipTests -DautoPublish=false
```

GPG 密码交互输入。如需免交互（CI），见下方「常见问题」。

上传成功后会看到：

```
[INFO] Deployment 9590fb21-a026-4451-9722-a7216b258f4d has been validated.
[INFO] To finish publishing visit https://central.sonatype.com/publishing/deployments
```

## 第 5 步：发布完成

1. 打开 https://central.sonatype.com/publishing/deployments
2. 检查校验结果，点击 **Publish**
3. 约 10~30 分钟后可在 https://repo1.maven.org/maven2/com/syt/ 看到

## 用户如何使用

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.1.0</version>
</dependency>
```

---

## 模块发布范围

| 模块 | 是否发布 | 说明 |
| --- | --- | --- |
| `ozon4j-model` | ✅ | 2422 个模型类 |
| `ozon4j-core` | ✅ | 门面 + 客户端 |
| `ozon4j-spring-boot-starter` | ✅ | Spring Boot 自动配置 |
| `ozon4j-test` | ✅ | 测试支持 |
| `ozon4j-parent` | ✅ | 父 pom |
| `ozon4j-generator` | ❌ | 内部工具，已在插件里 `excludeArtifacts` 排除 |

---

## 常见问题

### GPG 免交互（CI 环境）

用 loopback 模式把密码放进环境变量：

```bash
mvn clean deploy -DskipTests \
    -Dgpg.passphrase=$GPG_PASSPHRASE \
    -Dgpg.useagent=false
```

或在 `~/.gnupg/gpg.conf` 里持久化：

```
use-agent
pinentry-mode loopback
```

### 发布失败：`Invalid signature` / `Missing signature`

公钥没上传到密钥服务器。执行：

```bash
gpg --keyserver keyserver.ubuntu.com --send-keys <keyid>
gpg --keyserver keys.openpgp.org --send-keys <keyid>
```

然后用 `gpg --keyserver keyserver.ubuntu.com --recv-keys <keyid>` 验证能取回。

### 发布失败：`namespace not found` / 403

- groupId 未验证，回到第 1 步
- 或令牌错误，重新生成

### 发布失败：`Cannot publish ... already exists`

**Central 不支持覆盖已发布的版本**。必须升版本号重新发布。

### 只是想在本地给团队用

不用发布到 Central，直接：

```bash
mvn clean install
```

或在公司 Nexus 上部署：

```xml
<distributionManagement>
    <repository>
        <id>nexus</id>
        <url>https://nexus.company.com/repository/maven-releases/</url>
    </repository>
</distributionManagement>
```

然后 `mvn deploy`。

### 想先演练一遍（不上传）

生成 bundle 但不上传：

```bash
mvn clean deploy -DskipTests -Dcentral-publishing.skipUpload=true
```

产物在 `target/central-publishing/central-bundle.zip`，可以手动到 Portal 网页上传验证。

---

## pom 里已配好的内容

| 配置 | 位置 | 作用 |
| --- | --- | --- |
| `name` / `description` / `url` | 父 pom | Central 必需 |
| `licenses` | 父 pom | MIT |
| `developers` | 父 pom | 必需 |
| `scm` | 父 pom | 必需 |
| `maven-source-plugin` | 父 pom | 生成 `-sources.jar` |
| `maven-javadoc-plugin` | 父 pom | 生成 `-javadoc.jar` |
| `maven-gpg-plugin` | 父 pom | 生成 `.asc` 签名 |
| `central-publishing-maven-plugin` | 父 pom | 打包上传到 Portal |
