# AssetManagementSystem

基于 RuoYi 3.8.8 的资产管理系统后端服务，使用 Spring Boot、Spring Security、MyBatis Plus、MySQL、Redis 和 Swagger 构建。项目在 RuoYi 基础能力上扩展了资产采购、资产审核、资产入库、资产台账、资产维修、仓库、供应商、资产品类和计量单位等业务模块。

## 功能模块

- 系统管理：用户、角色、菜单、部门、岗位、字典、参数和通知公告。
- 权限认证：登录认证、验证码、Token 鉴权和接口权限控制。
- 系统监控：在线用户、登录日志、操作日志、缓存监控和服务监控。
- 定时任务：Quartz 任务管理和执行日志。
- 代码生成：基于数据库表结构生成基础 CRUD 代码。
- 资产管理：资产品类、供应商、计量单位、仓库、资产采购、采购审核、资产入库、资产明细和资产维修。
- 数据导出：基于 Excel 工具导出资产相关业务数据。

## 技术栈

- JDK 1.8
- Spring Boot 2.5.15
- Spring Security 5.7.12
- MyBatis Plus
- MySQL 5.7+ / 8.x
- Redis
- Druid
- Swagger 3
- Quartz
- Apache POI
- Maven

## 项目结构

```text
.
├── ruoyi-admin       # 启动模块和 Web 接口入口
├── ruoyi-common      # 通用工具、注解、异常、常量
├── ruoyi-framework   # 框架配置、安全认证、拦截器
├── ruoyi-system      # 系统管理模块
├── ruoyi-quartz      # 定时任务模块
├── ruoyi-generator   # 代码生成模块
├── ruoyi-asset       # 资产管理业务模块
├── sql               # 初始化 SQL 脚本
├── doc               # 项目文档
├── bin               # Windows 辅助脚本
├── pom.xml           # Maven 父工程
├── ry.sh             # Linux/macOS 启动脚本
└── ry.bat            # Windows 启动脚本
```

## 环境准备

1. 安装 JDK 1.8，并配置 `JAVA_HOME`。
2. 安装 Maven 3.6+。
3. 准备 MySQL 数据库，创建项目数据库。
4. 准备 Redis 服务。
5. 导入数据库脚本：

```sql
source sql/ry_20240629.sql;
source sql/quartz.sql;
```

## 配置说明

主要配置文件位于 `ruoyi-admin/src/main/resources`：

- `application.yml`：服务端口、文件上传、Redis、Token、日志等基础配置。
- `application-druid.yml`：MySQL 数据源和 Druid 连接池配置。

当前服务端口配置为：

```yaml
server:
  port: 11267
```

部署前请按实际环境修改数据库地址、账号、密码和 Redis 配置。

## 启动方式

在项目根目录执行：

```bash
mvn clean package -DskipTests
```

启动后端服务：

```bash
java -jar ruoyi-admin/target/ruoyi-admin.jar
```

开发环境也可以直接运行：

```bash
mvn spring-boot:run -pl ruoyi-admin -am
```

服务启动后默认访问地址：

```text
http://localhost:11267
```

Swagger 接口文档地址：

```text
http://localhost:11267/swagger-ui/index.html
```

## 常用命令

```bash
# 编译全部模块
mvn clean compile

# 打包全部模块
mvn clean package -DskipTests

# 仅启动 ruoyi-admin
mvn spring-boot:run -pl ruoyi-admin -am
```

## 资产模块说明

资产业务代码集中在 `ruoyi-asset` 模块，包名为 `com.mashang.asset`。主要接口包括：

- `AssetCategoryController`：资产品类管理。
- `AssetSupplierController`：供应商管理。
- `AssetUnitController`：计量单位管理。
- `AssetWarehouseController`：仓库管理。
- `AssetPurchaseController`：资产采购、提交审核、资产入库。
- `AssetAuditController`：资产审核。
- `AssetDetailController`：资产明细和维修发起。
- `AssetRepairController`：资产维修管理。
- `AssetAreaController`：省市区数据查询。

## 注意事项

- `target/`、日志文件、IDE 配置和系统临时文件不应提交到仓库。
- `uploadPath/` 用于运行期文件上传和导出，生产环境建议改为服务器持久化目录。
- 数据库和 Redis 连接信息请在部署前替换为当前环境配置。
- 如需修改文件上传大小，请同时检查 `application.yml` 和 `ruoyi-common/src/main/java/com/ruoyi/common/utils/file/FileUploadUtils.java` 中的限制。

## License

本项目基于 RuoYi 扩展开发，保留原项目许可证信息，详见 `LICENSE`。
