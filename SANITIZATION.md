# 脱敏说明（公开仓库必读）

本仓库来自 **B 站黑马程序员开源项目《苍穹外卖》** 的学习整理版本。我本人于 **2023 年—2024 年** 期间学习该项目。  
为了将代码公开托管（GitHub/Gitee 等），对仓库做了必要的安全清理，避免敏感信息泄露。

## 本仓库做过的处理

1. **移除/替换明文密钥与密码**
   - 数据库密码、Redis 密码、阿里云 OSS `accessKeyId/accessKeySecret`、微信 `appid/secret`、百度地图 `AK` 等，均不再以明文写入仓库。
   - 对于历史提交中出现过的字符串，已执行历史重写清理（确保旧提交中也不再可检索到明文密钥）。

2. **引入本地配置示例**
   - 新增 `sky-server/src/main/resources/application-dev.local.yml.example`（仅示例、不含真实密钥）。
   - 推荐开发者复制为 `application-dev.local.yml` 并自行填写，且该文件被 `.gitignore` 忽略。

3. **补充忽略规则**
   - 忽略 `target/`、日志文件、本地环境变量文件（如 `.env`）、本地配置（`application-*.local.yml`）等。

## 如何在本地安全配置

推荐两种方式（二选一或组合使用）：

### A. 使用本地配置文件（推荐）

1. 复制示例：
   - `application-dev.local.yml.example` → `application-dev.local.yml`
2. 启动时导入：
   - `--spring.config.import=optional:classpath:application-dev.local.yml`

### B. 使用环境变量

示例（按需设置）：

- `SKY_DATASOURCE_PASSWORD`
- `SKY_REDIS_PASSWORD`
- `SKY_ALIOSS_ACCESS_KEY_ID`
- `SKY_ALIOSS_ACCESS_KEY_SECRET`
- `SKY_ALIOSS_BUCKET_NAME`
- `SKY_WECHAT_APPID`
- `SKY_WECHAT_SECRET`
- `SKY_BAIDU_AK`

## 推送到远程仓库前的检查清单

推送前建议至少执行一次：

- 全仓搜索：`password|secret|token|access-key|ak|BEGIN PRIVATE KEY`
- 确认 `.gitignore` 已忽略本地配置与产物
- 确认历史中也不存在敏感串（例如用 `git log -S` 检索）

## 免责声明

本仓库为学习用途整理与脱敏复现，不提供任何真实的第三方服务凭据。请勿将生产密钥写入仓库或提交到公开平台。

