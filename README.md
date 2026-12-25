# 校园失物招领与物品借用管理系统（Spring Boot）

基于 Spring Boot 3 的校园失物招领 / 物品借用管理系统，采用 Spring Security 做认证与角色权限控制，
MyBatis-Plus 完成分页与数据访问，Redis 缓存热点数据，Thymeleaf 服务端渲染页面。

> 仓库地址：<https://github.com/534AI/lost-found-springboot>

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端框架 | Spring Boot 3.2.5（Java 17） |
| 安全 | Spring Security（表单登录、BCrypt 密码、角色鉴权、`@PreAuthorize`） |
| 持久层 | MyBatis-Plus 3.5.5（分页插件、自动填充、逻辑字段映射） |
| 缓存 | Redis（JSON 序列化、30 分钟 TTL，缓存失物列表） |
| 模板 | Thymeleaf |
| 数据库 | MySQL 8 |
| 构建 | Maven（含 `mvnw` wrapper） |

## 功能

- **登录 / 注册**：表单登录、BCrypt 加密存储、`ROLE_USER` / `ROLE_ADMIN` 两种角色
- **失物管理**：发布失物（物品名、描述、地点、丢失时间、联系方式）、分页列表（5 条/页）、
  编辑 / 删除；**非本人发布的内容不可编辑**（越权校验），删除仅管理员可操作
- **物品借用**：借用物品登记（名称、库存、存放位置、借用地点、状态流转：借用中 → 已归还）
- **缓存**：失物列表查询走 Redis 缓存，降低数据库压力
- **权限**：`/lost/**`、`/borrow/**` 登录后访问，`/admin/**` 仅 `ROLE_ADMIN`

## 快速开始

1. **初始化数据库**（MySQL 8）
   ```bash
   mysql -uroot -p < sql/schema.sql
   ```
2. **配置数据库账号**（不要写进代码，用环境变量）
   ```bash
   # application-dev.yml 中已用占位符：
   #   username: ${DB_USERNAME:root}
   #   password: ${DB_PASSWORD:your_mysql_password}
   set DB_USERNAME=root
   set DB_PASSWORD=你的MySQL密码
   ```
3. **启动 Redis**（默认 localhost:6379）与 **MySQL**
4. **运行**
   ```bash
   # Windows
   mvnw.cmd spring-boot:run
   # macOS / Linux
   ./mvnw spring-boot:run
   ```
5. 浏览器打开 <http://localhost:8081/login>

> 首次使用需要先注册账号；管理员可在数据库 `sys_user` 表将某账号 `role` 改为 `ROLE_ADMIN`。

## 目录结构

```
lost-found/
├── sql/schema.sql                      # 建库建表脚本
├── src/main/java/com/campus/lostfound/
│   ├── LostFoundApplication.java       # 启动类
│   ├── config/
│   │   ├── SecurityConfig.java         # 安全策略、BCrypt、角色权限
│   │   ├── MybatisPlusConfig.java      # 分页插件
│   │   ├── MyMetaObjectHandler.java    # createTime 自动填充
│   │   └── RedisConfig.java            # Redis 缓存与 JSON 序列化
│   ├── controller/                     # Index / LostItem / BorrowItem
│   ├── entity/                         # LostItem / BorrowItem / SysUser
│   ├── mapper/                         # MyBatis-Plus Mapper
│   └── service/                        # 业务接口与实现
├── src/main/resources/
│   ├── application.yml                 # 端口 8081，激活 dev
│   ├── application-dev.yml             # 数据源与 Redis（账号用环境变量占位）
│   ├── mapper/SysUserMapper.xml        # 按用户名查询
│   └── templates/                      # login / register / lost / borrow 页面
└── pom.xml
```

## 说明

- 本项目为课程设计作品（《软件框架技术》课程设计），代码结构与功能完整可运行。
- 敏感配置已脱敏：数据库账号密码通过环境变量注入，仓库内不含任何真实凭据。
- 已在 JDK 23 + Maven 3.9.9 下通过 `mvnw -DskipTests package` 构建验证（`pom.xml` 中显式声明了
  Lombok 注解处理器路径，避免 JDK 21+ 关闭隐式注解处理导致 `@Data` 不生效）。
