# 苍穹外卖（Sky Take Out）- 学习项目（脱敏版）

> 说明：本仓库为 **B 站黑马程序员开源项目《苍穹外卖》** 的学习整理版本。  
> 我本人于 **2023 年—2024 年** 期间学习与跟练该项目，并在此基础上做了必要的脱敏与补充文档，便于公开托管与复现。

## 项目简介

“苍穹外卖”是一个典型的餐饮外卖业务实战项目，覆盖了从用户下单到商家接单/派送/完成以及数据统计等相对完整的业务闭环，常用于 Spring Boot + SSM 技术栈的综合训练。  
公开资料中也有对该项目技术栈与业务模块的总结与笔记，可供参考：

- 黑马程序员项目发布说明（新闻稿）：[一键免费学！黑马程序员全新编程实战项目《苍穹外卖》发布！](https://www.itheima.com/news/20230706/181545.html)
- 在线讲义/笔记（第三方整理，版权归属黑马程序员）：[苍穹外卖讲义（在线预览）](https://mouday.github.io/java-cqwm/)

## 代码结构

该仓库为 Maven 多模块工程：

- `sky-common`：通用工具类、常量、JWT/OSS/微信支付相关工具与配置
- `sky-pojo`：DTO/VO/Entity 等数据模型
- `sky-server`：后端服务（Spring Boot），包含 Controller/Service/Mapper 等

## 配置说明（重要）

本仓库已做 **脱敏处理**：任何真实账号、密钥、连接串等敏感信息都不应提交到 Git 仓库中。

本项目默认使用：

- `sky-server/src/main/resources/application.yml`：通用配置（尽量使用环境变量/占位符）
- `sky-server/src/main/resources/application-dev.yml`：开发环境示例（已改为环境变量占位符）
- `sky-server/src/main/resources/application-dev.local.yml.example`：本地个人配置示例（**不要提交**，请复制为 `application-dev.local.yml`）

### 本地启动推荐做法

1. 复制本地示例文件：
   - 将 `application-dev.local.yml.example` 复制为 `application-dev.local.yml`
2. 启动时显式导入本地配置（避免误提交）：
   - 添加启动参数：`--spring.config.import=optional:classpath:application-dev.local.yml`
3. 或者使用环境变量注入敏感项（如 OSS/微信/百度 AK 等）。

更详细的脱敏说明见：[`SANITIZATION.md`](./SANITIZATION.md)

## 声明与致谢

- 本项目为学习用途整理，核心业务/代码来源于 **B 站黑马程序员开源项目《苍穹外卖》**。
- 本仓库仅做学习记录与脱敏复现，**不保证**与原课程资料完全一致；如需系统学习请以黑马官方课程/资料为准。

