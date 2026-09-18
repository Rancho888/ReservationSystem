# 订餐系统 (ReservationSystem)

一个基于 Android 的美食外卖订餐应用，支持店铺浏览、在线点餐、购物车、AI 智能推荐和用户管理。

## 功能特性

### 用户系统
- **登录 / 注册 / 忘记密码** — Room 数据库存储用户信息，支持记住密码
- **个人中心** — 头像选择（6 款可选）、手机号设置、收货地址管理
- **切换账号 / 退出登录** — 清除登录状态回到登录页

### 店铺浏览
- **10 家模拟店铺** — 麻辣烫、黄焖鸡、煲仔饭、水饺、烧烤、米线、卤味、炒饭、甜品、韩式炸鸡
- **Banner 展示** — 店铺列表顶部 Banner 位
- **下拉刷新** — SwipeRefreshLayout 支持
- **菜品详情弹窗** — 查看菜品配料、月销量、价格等信息

### 购物车 & 下单
- **实时购物车** — 加菜、加减数量、自动计算总价和配送费
- **迷你购物车** — 店铺详情页底部悬浮购物车
- **下单支付** — 选择收货地址、确认订单、保存订单记录

### AI 智能推荐
- **千问 API 集成** — 对接阿里云 DashScope（`qwen3.7-plus` 模型）
- **智能推荐** — 将店铺和菜品数据发送给 AI，获取个性化推荐
- **快捷标签** — 一键触发"想吃辣的""实惠推荐""快速送达"
- **本地兜底** — API 不可用时自动降级为关键词匹配推荐

### 订单管理
- **订单历史** — LiveData 实时展示，按时间倒序
- **订单状态着色** — 已支付（蓝）、配送中（橙）、已完成（绿）、已取消（灰）
- **收货地址 CRUD** — 支持新增、编辑、删除地址

## 技术栈

| 类别 | 技术 | 版本 |
|------|------|------|
| 语言 | Java | 1.8 |
| 最低 SDK | Android 8.0 (API 26) | — |
| 目标 SDK | Android 13 (API 33) | — |
| 构建工具 | Gradle (Kotlin DSL) + AGP | 7.3.1 |
| UI 框架 | Material Design Components | 1.4.0 |
| 数据库 | Room | 2.3.0 |
| 图片加载 | Glide | 4.12.0 |
| 网络请求 | Retrofit2 + OkHttp3 | 2.9.0 / 4.9.3 |
| JSON 解析 | Gson | 2.8.9 |
| 架构组件 | LiveData（Room 响应式查询） + ViewBinding | — |

## 项目结构

```
app/src/main/java/com/example/reservationsystem/
├── ReservationApplication.java          # 自定义 Application
├── data/
│   ├── main/MainActivity.java           # 首页店铺列表
│   ├── model/                           # 数据模型 (User, Shop, Order, MenuItem...)
│   ├── local/                           # Room 数据库 + DAO
│   ├── network/                         # Retrofit 网络层
│   └── repository/                      # 数据仓库 (Mock 数据 + AI 接口)
└── ui/
    ├── login/LoginActivity.java         # 登录注册
    ├── shop/                            # 店铺详情 + 菜单 + 购物车
    ├── order/OrderActivity.java         # 下单支付
    └── user/                            # 个人中心 + 地址 + 订单历史
```

## 数据库设计

数据库名：`reservation_system_db`

| 表 | 说明 | 主要字段 |
|----|------|----------|
| `users` | 用户 | id, username, password, phone, avatar |
| `addresses` | 收货地址 | id, userId, name, phone, detail |
| `order_records` | 订单记录 | id, userId, shopName, totalPrice, status, createTime |

## 快速开始

### 环境要求
- Android Studio Dolphin (2021.3.1) 或更高版本
- JDK 8+
- Android SDK 33

### 克隆 & 构建

```bash
git clone <your-repo-url>
cd ReservationSystem
```

用 Android Studio 打开项目，等待 Gradle 同步完成后点击 **Run** 即可。

### 配置 AI 推荐功能

AI 推荐功能使用阿里云百炼（DashScope）API。在项目根目录的 `local.properties` 文件中配置你的 API Key（该文件已被 `.gitignore` 忽略，不会提交到仓库）：

```properties
QWEN_API_KEY=your-api-key-here
```

> API Key 获取地址：[https://dashscope.console.aliyun.com/](https://dashscope.console.aliyun.com/)

不配置 API Key 也可正常使用，AI 功能会自动降级为本地关键词匹配。

## 权限

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```



本项目仅供安卓开发学习作业使用。
