# RuoYi-Vue Mall（多商户商城后台）

基于 [RuoYi-Vue v3.9.2](https://gitee.com/y_project/RuoYi-Vue) 二次开发的 B2C/B2B **商城后台管理系统**，在若依权限体系上扩展了完整 `mall_*` 业务模块，并实现 **平台管理员 / 商户管理员** 多租户数据隔离。

> 上游框架：Spring Boot + Vue2 + Element UI + MyBatis + Redis + JWT  
> 业务包名：`com.ruoyi.mall` · 前端模块：`ruoyi-ui/src/views/mall`

[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![RuoYi](https://img.shields.io/badge/Upstream-RuoYi--Vue%203.9.2-green.svg)](https://gitee.com/y_project/RuoYi-Vue)

---

## 功能概览

### 商城业务（已实现）

| 模块 | 说明 |
|------|------|
| 商品中心 | 分类、品牌、类型、SPU/SKU、库存、评价、问答 |
| 订单中心 | 订单、明细、售后、支付流水、订单配置 |
| 会员中心 | 会员、等级、积分/余额流水 |
| 营销中心 | 分销员、佣金流水 |
| 配送结算 | 快递公司、运费模板、结算单、发票 |
| 商户店铺 | 商户入驻、店铺、商品审核、客服留言 |
| 数据报表 | 经营看板、订单/商品/会员报表 |

### 多商户隔离（Phase B）

- 平台管理员（`admin`）：查看全部数据
- 商户管理员（`merchant1~3`）：仅查看本商户数据
- 隔离维度：`merchant_id` 字段 + 订单链路 `order_id` 关联
- 前端：商户账号隐藏「商户」筛选项，自动绑定当前商户
- 后台：**系统管理 → 用户管理** 可配置账号所属商户

详细设计见 [`docs/商户菜单权限设计.md`](docs/商户菜单权限设计.md)

---

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Java 17+、Spring Boot 4.x、Spring Security、MyBatis |
| 前端 | Vue 2、Element UI、Vuex、Axios |
| 数据库 | MySQL 8.x（库名 `ry`） |
| 缓存 | Redis |
| 构建 | Maven、Vue CLI |

---

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- Node.js 14+（推荐 16+）
- MySQL 8.x
- Redis

### 2. 克隆与配置

```bash
git clone https://github.com/<your-username>/RuoYi-Vue-Mall.git
cd RuoYi-Vue-Mall
```

**数据库配置**（勿将真实密码提交到 Git）：

```bash
cp ruoyi-admin/src/main/resources/application-druid.yml.example \
   ruoyi-admin/src/main/resources/application-druid.yml
```

编辑 `application-druid.yml`，填写 MySQL 地址、用户名、密码。

### 3. 初始化数据库

```bash
# 1) 若依基础库
mysql -u root -p ry < sql/ry_20260417.sql

# 2) 商城模块 SQL（按任务编号顺序执行 sql/mall_task*.sql）
# 3) 商户角色与测试账号
mysql -u root -p ry < sql/mall_task29_merchant_role.sql
mysql -u root -p ry < sql/mall_task30_user_merchant_id.sql
```

完整任务清单见 [`docs/任务路线图.md`](docs/任务路线图.md)。

### 4. 启动 Redis

确保 Redis 运行在 `localhost:6379`（或修改 `application.yml` 中 Redis 配置）。

### 5. 启动后端

```bash
mvn clean package -DskipTests
java -jar ruoyi-admin/target/ruoyi-admin.jar
```

默认端口：**8081**

### 6. 启动前端

```bash
cd ruoyi-ui
npm install
npm run dev
```

默认端口：**8082** · 浏览器访问 http://localhost:8082

---

## 测试账号

| 账号 | 密码 | 角色 | 说明 |
|------|------|------|------|
| `admin` | `admin123` | 超级管理员 | 平台全量数据 |
| `merchant1` | `admin123` | 商户管理员 | 绑定 merchant_id=1 |
| `merchant2` | `admin123` | 商户管理员 | 绑定 merchant_id=2 |
| `merchant3` | `admin123` | 商户管理员 | 绑定 merchant_id=3 |

> 修改菜单/角色/商户绑定后，需 **重新登录** 刷新权限缓存。

### 新建商户账号（admin 操作）

1. **商城管理 → 商户管理**：创建商户主体  
2. **系统管理 → 用户管理 → 新增**：角色选「商户管理员」，**所属商户** 选对应商户  
3. 保存后通知用户重新登录

---

## 项目结构

```
RuoYi-Vue/
├── ruoyi-admin/          # 启动入口、Controller（含 mall）
├── ruoyi-system/         # 业务层（com.ruoyi.mall）
├── ruoyi-ui/             # Vue2 前端（views/mall）
├── sql/                  # 建表、菜单、测试数据、验证脚本
├── docs/                 # 需求分析、数据库总纲、路线图、权限设计
└── scripts/              # API 隔离验证脚本（PowerShell）
```

---

## 商户隔离验证

SQL 验证脚本（示例）：

```bash
mysql -u root -p ry < sql/verify_taskB55_order_chain_scope.sql
mysql -u root -p ry < sql/verify_taskB66_shop_finance_scope.sql
```

API 抽查脚本（需关闭验证码、后端 8081 运行）：

```powershell
powershell -ExecutionPolicy Bypass -File scripts/verify_taskB55_api_scope.ps1
powershell -ExecutionPolicy Bypass -File scripts/verify_taskB66_api_scope.ps1
```

---

## 文档

| 文档 | 说明 |
|------|------|
| [`docs/需求分析.md`](docs/需求分析.md) | 业务需求与角色定义 |
| [`docs/数据库总纲.md`](docs/数据库总纲.md) | 37 张 mall 表设计 |
| [`docs/任务路线图.md`](docs/任务路线图.md) | 28 任务开发顺序 |
| [`docs/商户菜单权限设计.md`](docs/商户菜单权限设计.md) | 商户角色与菜单权限 |

---

## 安全提示（公开仓库必读）

以下内容 **不要提交到 Git**（已在 `.gitignore` 中忽略）：

| 文件 | 说明 |
|------|------|
| `application-druid.yml` | 本地数据库密码（从 `.example` 复制） |
| `.mysql-tmp.cnf` | 本地 MySQL 客户端配置 |
| `dump.rdb` | Redis 快照 |

**首次克隆后配置数据库：**

```bash
cp ruoyi-admin/src/main/resources/application-druid.yml.example \
   ruoyi-admin/src/main/resources/application-druid.yml
# 编辑 application-druid.yml，填入真实 MySQL / Druid 密码
```

仓库内仅保留 `application-druid.yml.example` 作为模板，不含真实密钥。

---

## 致谢与许可

本项目基于 **[RuoYi-Vue](https://gitee.com/y_project/RuoYi-Vue)** 开源框架扩展，遵循 [MIT License](LICENSE)。

若依官方文档：http://doc.ruoyi.vip

---

## 后续规划

- [ ] Phase C：独立商户门户 / 入驻流程
- [ ] 优惠券、限时活动等营销模块完善
- [ ] Docker Compose 一键部署
