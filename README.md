# 🎮 游易�?(YouYi Platform)

<div align="center">

**基于 Spring Boot + Vue 的游戏皮肤交易系�?*

[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-green.svg)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-2.x-brightgreen.svg)](https://vuejs.org/)
[![JDK](https://img.shields.io/badge/JDK-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)

</div>

---

## 📖 项目简�?

游易网是一个基�?RuoYi-Vue 快速开发框架构建的**游戏皮肤交易系统**，专注于为游戏玩家提供安全、便捷的游戏虚拟物品交易服务�?

系统支持 **CSGO**�?*三角洲行�?* 等多款热门游戏的皮肤交易，提供商品发布、在线交易、购物车、收藏、充值等完整电商功能，并集成 **AI 智能客服** 提升用户体验�?

### �?核心特�?

- 🎯 **多游戏支�?* - 支持 CSGO、三角洲行动等多款游戏的皮肤交易
-  **完整电商流程** - 商品发布、浏览、购物车、下单、支付、收货全流程
- 💰 **虚拟货币系统** - 自有�?三角�?虚拟货币体系，支持充值和消费
- 🤖 **AI 智能客服** - 集成阿里云通义千问，提供智能问答服�?
-  **自动/手动发货** - 支持自动发货和手动发货两种模�?
-  **商品收藏推荐** - 收藏功能和智能推荐系�?
- 🔐 **安全可靠** - 基于 Spring Security + JWT 的权限认�?
- 📊 **数据统计** - 完善的订单、钱包流水统计功�?

---

## 🏗�?技术架�?

### 后端技术栈

| 技�?| 版本 | 说明 |
|------|------|------|
| **Spring Boot** | 4.0.3 | 核心框架 |
| **Spring Security** | - | 安全框架 |
| **MyBatis** | 4.0.1 | ORM 框架 |
| **Druid** | 1.2.28 | 数据库连接池 |
| **Redis** | - | 缓存数据�?|
| **JWT** | 0.9.1 | Token 认证 |
| **FastJSON2** | 2.0.61 | JSON 解析�?|
| **DashScope SDK** | 2.15.0 | 阿里云通义千问 |
| **PageHelper** | 2.1.1 | 分页插件 |
| **Swagger/SpringDoc** | 3.0.2 | API 文档 |

### 前端技术栈

| 技�?| 说明 |
|------|------|
| **Vue** | 渐进�?JavaScript 框架 |
| **Element UI** | 桌面端组件库 |
| **Vue Router** | 路由管理 |
| **Vuex** | 状态管�?|
| **Axios** | HTTP 客户�?|

### 数据�?

- **MySQL 8.0** - 关系型数据库
- **Redis** - 缓存�?Session 存储

---

## 📦 项目结构

```
GameTradingSystem/
├── RuoYi-Vue-master/
�?  ├── ruoyi-admin/          # 启动模块
�?  ├── ruoyi-framework/      # 框架核心
�?  ├── ruoyi-system/         # 系统模块（用户、角色、权限等�?
�?  ├── ruoyi-common/         # 通用工具
�?  ├── ruoyi-game-trade/     # 🎮 游戏交易模块（核心业务）
�?  �?  ├── controller/       # 控制器层�?3个Controller�?
�?  �?  ├── domain/           # 实体类（11个Domain�?
�?  �?  ├── dto/              # 数据传输对象
�?  �?  ├── enums/            # 枚举�?
�?  �?  ├── mapper/           # 数据访问�?
�?  �?  └── service/          # 业务逻辑�?
�?  ├── ruoyi-generator/      # 代码生成�?
�?  ├── ruoyi-quartz/         # 定时任务
�?  ├── ruoyi-ui/             # 前端项目
�?  └── sql/                  # 数据库脚�?
�?      ├── game_trade_complete.sql   # 游戏交易表结�?
�?      ├── ry_20250522.sql          # 若依基础�?
�?      └── quartz.sql                # 定时任务�?
```

---

## 🗄�?数据库设�?

### 核心业务表（11张）

| 表名 | 说明 | 主要功能 |
|------|------|----------|
| `game_info` | 游戏信息�?| 管理支持的游戏（CSGO、三角洲行动等） |
| `skin_category` | 皮肤分类�?| 树形分类结构（步枪、手枪、狙击枪等） |
| `skin_rarity` | 皮肤品质�?| 稀有度等级（消费级到非凡共8级） |
| `trade_product` | 交易商品�?| 商品发布、库存、价格、审核等 |
| `trade_order` | 交易订单�?| 订单状态流转、支付、发货等 |
| `order_product` | 订单商品关联�?| 订单与商品的多对多关�?|
| `product_favorite` | 商品收藏�?| 用户收藏功能 |
| `user_wallet` | 用户钱包�?| 余额、冻结金额、支付密�?|
| `wallet_flow` | 钱包流水�?| 充值、消费、退款等流水记录 |
| `recharge_record` | 充值记录表 | 充值订单、支付方式、汇�?|
| `cart` | 购物车表 | 购物车管�?|

### 数据库特�?

- �?完善的索引设计，提升查询性能
- �?软删除机制（`del_flag`�?
- �?审计字段（`create_by`、`create_time`、`update_by`、`update_time`�?
- �?预置初始化数据（游戏、分类、品质等�?

---

## 🚀 快速开�?

### 环境要求

- **JDK**: 17 或以�?
- **Maven**: 3.6+
- **MySQL**: 8.0+
- **Redis**: 5.0+
- **Node.js**: 14+（前端开发）

### 1. 克隆项目

```bash
git clone https://gitee.com/sxyz-zsx/youyi-platform.git
cd youyi-platform
```

### 2. 初始化数据库

```bash
# 创建数据�?
mysql -u root -p -e "CREATE DATABASE gamesystem DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"

# 导入基础�?
mysql -u root -p gamesystem < RuoYi-Vue-master/sql/ry_20250522.sql

# 导入游戏交易�?
mysql -u root -p gamesystem < RuoYi-Vue-master/sql/game_trade_complete.sql

# 导入定时任务表（可选）
mysql -u root -p gamesystem < RuoYi-Vue-master/sql/quartz.sql
```

### 3. 修改配置

> ⚠️ **安全提示**: 请勿将包含真实密码的配置文件提交到代码仓库！

编辑 `ruoyi-admin/src/main/resources/application-druid.yml`�?

```yaml
spring:
  datasource:
    druid:
      master:
        url: jdbc:mysql://localhost:3306/gamesystem?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8
        username: your_database_username
        password: your_database_password
```

编辑 `ruoyi-admin/src/main/resources/application.yml`，配�?Redis�?

```yaml
spring:
  redis:
    host: localhost
    port: 6379
    password: your_redis_password  # 如无密码可删除此�?
```

如需使用 AI 客服功能，配置通义千问 API Key�?

```yaml
# �?application.yml 中添�?
dashscope:
  api-key: your_dashscope_api_key  # 请从阿里云控制台获取
```

### 4. 启动后端

```bash
cd RuoYi-Vue-master

# 编译项目
mvn clean install

# 启动服务
cd ruoyi-admin
mvn spring-boot:run

# 或者直接运�?
java -jar target/ruoyi-admin.jar
```

启动成功后会看到若依�?ASCII Art 标志 🎉

### 5. 启动前端（可选）

```bash
cd RuoYi-Vue-master/ruoyi-ui

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

### 6. 访问系统

- **后端 API**: http://localhost:8080
- **前端界面**: http://localhost:80 （前端启动后�?
- **API 文档**: http://localhost:8080/swagger-ui.html
- **管理后台**: http://localhost:8080/admin
  - 默认账号: `admin`
  - 默认密码: `admin123`（首次登录后请立即修改）

---

## 🎯 核心功能模块

### 1. 游戏管理模块

```java
// 游戏信息管理
- 游戏列表查询（分页、搜索）
- 游戏信息新增/编辑/删除
- 游戏图标上传
- 游戏状态管理（启用/停用�?
```

### 2. 商品管理模块

```java
// 交易商品管理
- 商品发布（支持多图片上传�?
- 商品搜索（游戏、分类、品质、价格区间）
- 商品审核（待审核、已通过、已拒绝�?
- 库存管理
- 自动/手动发货配置
- 商品推荐/热门标记
```

### 3. 订单交易模块

```java
// 订单全流程管�?
- 创建订单（支持购物车批量下单�?
- 订单状态流转：
  00 待付�?�?01 待发�?�?02 待收�?�?03 已完�?
  �?10 已取�?/ 11 退款中 / 12 已退�?
- 支付方式：钱包支付、支付宝、微�?
- 订单查询（买�?卖家视角�?
```

### 4. 钱包支付模块

```java
// 虚拟货币系统
- 钱包余额管理
- 充值功能（支持支付宝、微信、银行卡�?
- 支付密码设置
- 钱包流水记录
- 冻结/解冻资金
```

### 5. AI 智能客服

```java
// 集成阿里云通义千问
- 智能问答
- 交易问题咨询
- 商品信息查询
- 订单状态查�?
```

### 6. 推荐系统

```java
// 智能推荐
- 根据浏览历史推荐
- 根据收藏推荐
- 热门商品推荐
- 新品推荐
```

---

##  安全特�?

- �?**JWT Token 认证** - 无状态认证机�?
- �?**Spring Security** - 细粒度权限控�?
- �?**数据权限** - 基于角色的数据范围控�?
- �?**验证�?* - 登录验证码防�?
- �?**支付密码** - 钱包支付二次验证
- �?**XSS 防护** - 跨站脚本攻击防护
- �?**SQL 注入防护** - MyBatis 参数化查�?
- �?**接口限流** - 防止恶意请求

---

##  系统监控

- 📈 **服务监控** - CPU、内存、磁盘、堆栈信�?
- 🔍 **缓存监控** - Redis 缓存查询和统�?
- 📝 **操作日志** - 系统操作记录
- 🔐 **登录日志** - 登录成功/失败记录
- 👥 **在线用户** - 当前活跃用户监控
- 💾 **连接池监�?* - Druid 连接池状�?
-  **定时任务** - Quartz 任务调度管理

---

## 🛠�?开发指�?

### 代码生成�?

项目内置代码生成器，可快速生�?CRUD 代码�?

1. 登录管理后台
2. 进入 **系统工具 �?代码生成**
3. 导入数据库表
4. 配置生成信息
5. 下载生成的代�?

生成的代码包含：
- �?Controller �?
- �?Service �?
- �?Mapper �?
- �?Domain 实体�?
- �?Mapper XML
- �?Vue 前端页面

### 自定义业务开�?

以添加新游戏为例�?

```java
// 1. �?GameInfoController 中已有现成的 CRUD 接口
@PostMapping
public AjaxResult add(@RequestBody GameInfo gameInfo) {
    return toAjax(gameInfoService.insertGameInfo(gameInfo));
}

// 2. 前端调用 API
import { addGame } from '@/api/game/gameInfo'

addGame({
  gameName: 'APEX英雄',
  gameIcon: '/images/games/apex.png',
  gameDescription: 'Apex Legends',
  sortOrder: 3,
  status: '0'
})
```

---

## 📝 API 文档

项目使用 SpringDoc 自动生成 API 文档�?

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

主要 API 端点�?

| 模块 | 路径前缀 | 说明 |
|------|----------|------|
| 游戏管理 | `/game/info` | 游戏信息 CRUD |
| 分类管理 | `/game/category` | 皮肤分类 CRUD |
| 商品管理 | `/game/product` | 商品发布、查询、审�?|
| 订单管理 | `/game/order` | 订单创建、查询、状态管�?|
| 购物�?| `/game/cart` | 购物车增删改�?|
| 钱包管理 | `/game/wallet` | 钱包余额、流�?|
| 充值管�?| `/game/recharge` | 充值记录、支�?|
| 收藏管理 | `/game/favorite` | 商品收藏 |
| AI 客服 | `/game/ai/chat` | 智能问答 |
| 推荐系统 | `/game/recommend` | 商品推荐 |

---

##  前端界面

### 管理后台功能

- 用户管理、角色管理、权限管�?
- 游戏管理、分类管理、品质管�?
- 商品管理（审核、上下架、推荐）
- 订单管理（订单列表、详情、发货）
- 充值管理、钱包管�?
- 数据统计报表

### 用户前台功能（需自行开发）

- 游戏皮肤浏览和搜�?
- 商品详情查看
- 购物车管�?
- 下单支付
- 订单管理
- 个人中心

---

##  贡献指南

欢迎贡献代码、报告问题或提出建议�?

1. Fork 本仓�?
2. 创建特性分�?(`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

---

##  开源协�?

本项目采�?**MIT** 协议开源，详细信息请查�?[LICENSE](LICENSE) 文件�?

---

##  作�?

- **张圣** - [sxyz-zsx](https://gitee.com/sxyz-zsx)

---

## 🙏 致谢

- [RuoYi-Vue](https://gitee.com/y_project/RuoYi-Vue) - 优秀的前后端分离快速开发框�?
- [Spring Boot](https://spring.io/projects/spring-boot) - 强大的后端框�?
- [Vue.js](https://vuejs.org/) - 渐进�?JavaScript 框架
- [Element UI](https://element.eleme.io/) - 桌面端组件库
- [阿里云通义千问](https://help.aliyun.com/zh/dashscope/) - AI 大模型服�?

---

## 📞 联系方式

如有问题或建议，欢迎通过以下方式联系�?

-  Email: [zhangshengxyz@163.com](mailto:zhangshengxyz@163.com)
-  Issues: [提交 Issue](https://gitee.com/sxyz-zsx/youyi-platform/issues)
- 💬 交流�? 请联系作者获�?

---

<div align="center">

**�?如果这个项目对你有帮助，请给一�?Star 支持一下！�?*

Made with ❤️ by 张圣

</div>
