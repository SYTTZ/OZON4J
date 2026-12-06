# GPG 签名密钥备份说明

Maven Central 发布**必须**用 GPG 签名。私钥一旦丢失，就无法再发布新版本
（Central 不允许覆盖已发布版本，换新密钥会导致历史版本签名无法验证）。

## 密钥信息

| 项 | 值 |
| --- | --- |
| Key ID | `1B83DC3FE91C5654` |
| 完整指纹 | `50460051A3F765654AF3EFC11B83DC3FE91C5654` |
| 用户 | `SYTTZ <158677070@qq.com>` |
| 算法 | RSA 4096（主密钥 + 子密钥） |
| 有效期 | 永不过期 |
| 创建时间 | 2026-12-06 |
| 密码 | **空**（无保护，便于自动化发布） |

公钥已上传至 `keys.openpgp.org`，Central 通过它验证签名。

## 备份位置

### 1. macOS 钥匙串（主要备份）

```bash
# 查看条目
security find-generic-password -s "ozon4j-gpg-signing-key"

# 取回私钥
security find-generic-password -s "ozon4j-gpg-signing-key" -w > secret-key.asc

# 取回吊销证书
security find-generic-password -s "ozon4j-gpg-revocation" -w > revocation-cert.rev
```

在「钥匙串访问」App 里搜索 `ozon4j` 也能看到。

### 2. 文件（`~/ozon4j-keys/`）

| 文件 | 说明 | 权限 |
| --- | --- | --- |
| `secret-key.asc` | **私钥**（最关键） | 600 |
| `public-key.asc` | 公钥 | 644 |
| `revocation-cert.rev` | 吊销证书 | 600 |

> ⚠️ 建议把这三个文件复制到**离机存储**（加密 U 盘、密码管理器附件、私密云盘），
> 然后删除本机副本。本机硬盘损坏会同时丢失密钥和备份。

## 恢复流程

在新的机器上：

```bash
# 1. 安装 GPG
brew install gnupg

# 2. 导入私钥（从钥匙串取回或直接用备份文件）
gpg --batch --import secret-key.asc

# 3. 验证
gpg --list-secret-keys --keyid-format LONG
# 应该看到 sec rsa4096/1B83DC3FE91C5654

# 4. 测试签名
echo test > /tmp/t.txt
gpg --batch --yes --detach-sign -u 1B83DC3FE91C5654 /tmp/t.txt
ls /tmp/t.txt.sig     # 存在即成功

# 如果新机器没有公钥，重新上传（通常不需要，已在 keyserver 上）
gpg --keyserver hkps://keys.openpgp.org --send-keys 1B83DC3FE91C5654
```

## 吊销密钥

如果私钥泄漏：

```bash
# 1. 编辑吊销证书，删掉 ":-----" 那一行之前的说明文字
cp revocation-cert.rev /tmp/revoke.asc
# 用编辑器打开 /tmp/revoke.asc，删除开头的说明文字，
# 只保留 ":-----BEGIN PGP PUBLIC KEY BLOCK-----" 这一行开始的内容

# 2. 导入并发布吊销
gpg --import /tmp/revoke.asc
gpg --keyserver hkps://keys.openpgp.org --send-keys 1B83DC3FE91C5654

# 3. 生成新密钥并重新上传
gpg --gen-key
gpg --keyserver hkps://keys.openpgp.org --send-keys <新 keyid>
```

> 吊销**不可撤销**，操作前请确认。

## 安全检查清单

- [ ] 私钥已存入钥匙串
- [ ] 私钥文件已复制到离机存储
- [ ] 吊销证书已备份到与私钥**不同**的位置
- [ ] 已删除本机多余的明文副本
- [ ] Central Portal 令牌已重置（旧令牌曾出现在聊天记录中）

## 相关文档

- [发布到 Maven Central](publishing.md)
- [OpenPGP 密钥管理](https://www.gnupg.org/gph/en/manual.html)
