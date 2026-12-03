<div align="center">

# **省钱兄JAVA在线问诊四端开源系统（JAVA + Uni-app + Vue2）**

**服务端 · 管理端 · 用户端 · 医生端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](server/pom.xml)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](server/pom.xml)
[![Vue](https://img.shields.io/badge/Vue-2.5-42b883.svg)](admin/package.json)
[![uni-app](https://img.shields.io/badge/uni--app-Vue%203-2b9939.svg)](user/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄JAVA在线问诊四端开源系统**是一套患者问诊、医生接诊和后台运营的业务系统，采用前后端分离架构。服务端、管理端、用户端、医生端全套代码开源。用户端和医生端的应用名都是「在线问诊」，管理端窗口标题是「在线问诊系统」。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）构建，工程名 `zxwz`，负责接口、数据库，以及支付、短信、文件上传、腾讯云实时音视频等外部能力。启动类是 `com.sqx.SqxApplication`。控制台出现「陪诊项目启动成功」即表示起来了。
管理端基于 **Vue 2.5** 与 **Element UI** 开发。工作人员在电脑浏览器里管理用户、医生、医院、科室和患者，处理问诊订单、咨询记录和商城订单，并填写微信、支付宝、短信参数。
用户端基于 **uni-app**（Vue 3）开发，覆盖 H5 与微信小程序。底部四个栏目是 **首页**、**商城**、**消息**、**我的**。用户可以按城市搜索疾病、科室、医生和医院，发起快速问诊，查看医院和科室，用图文、电话、语音或视频咨询医生。
医生端同样基于 **uni-app**（Vue 3）。底部三个栏目是 **工作台**、**消息**、**我的**。医生查看待接诊、问诊中和已结束的数量，回复患者，开处方，并查看收入。

本仓库为四端全套源码。用户端线上 H5 是 [https://zxwz.xianmxkj.com](https://zxwz.xianmxkj.com)，页面标题为「在线问诊」。医生端线上 H5 是 [https://zxwzys.xianmxkj.com](https://zxwzys.xianmxkj.com)，页面标题为「医生工作台」。用户端接口写在 [`user/common/config.js`](user/common/config.js)，当前指向 `https://zxwz.xianmxkj.com/sqx_fast`。医生端接口写在 [`doctor/common/config.js`](doctor/common/config.js)，当前指向 `https://zxwzys.xianmxkj.com/sqx_fast`。管理端开发代理写在 [`admin/config/index.js`](admin/config/index.js)，当前指向 `https://zxwzadmin.xianmxkj.com/sqx_fast/`。

- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **产品官网**：[https://www.xiansqx.cn](https://www.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/ssqx-onlinewenzhen.git](https://gitee.com/maxiaodong1996/sqx-onlinewenzhen.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-onlinewenzhen.git](https://github.com/yuyang7816/sqx-onlinewenzhen.git)

## **2. 移动端界面预览**

截图来自本项目线上 H5，按手机宽度截取。用户端是 [https://zxwz.xianmxkj.com](https://zxwz.xianmxkj.com)，底部栏目是 **首页**、**商城**、**消息**、**我的**。医生端是 [https://zxwzys.xianmxkj.com](https://zxwzys.xianmxkj.com)，底部栏目是 **工作台**、**消息**、**我的**。

截图时用户端首页定位失败，城市显示「未知」，医生列表接口没有返回数据，所以是空列表。用户端和医生端的消息页都没有会话。商城、我的、登录，以及医生端工作台，是同一时间打开的真实页面。医生端未登录，问诊数字为 0。

**用户端**

<div align="center">

| 首页 | 商城 | 消息 | 我的 | 登录 |
| :---: | :---: | :---: | :---: | :---: |
| <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/8a0976fbdadc8466607a5a2b34d8d338.png" width="160" alt="用户端首页" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/09ac32fe6996c3f3cc28a56ee9098707.png" width="160" alt="用户端商城" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/2235d2d3075e47776c8fd6def1565c7b.png" width="160" alt="用户端消息" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/ed2aa389d4af3176cbc5ecc7951016fd.png" width="160" alt="用户端我的" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/574ae35cae711d1188edd6276e9fb18c.png" width="160" alt="用户端登录" /> |

</div>

**医生端**

<div align="center">

| 工作台 | 消息 | 我的 | 登录 |
| :---: | :---: | :---: | :---: |
| <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/72e3475b36f42687a3150f8b1eaf4c21.png" width="160" alt="医生端工作台" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/e4411cb427a00c55d526e39496dcac22.png" width="160" alt="医生端消息" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/c02e8ac93d366513acc93108d989ce28.png" width="160" alt="医生端我的" /> | <img src="https://zxwz.xianmxkj.com/file/uploadPath/2026/11/16/d5680ae5745a47ad30b75738a39dee5b.png" width="160" alt="医生端登录" /> |

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，然后用户端和医生端。** 要登录本机数据、审核医生和订单，需要服务端已经启动。只想先看界面时，用户端 [https://zxwz.xianmxkj.com](https://zxwz.xianmxkj.com) 和医生端 [https://zxwzys.xianmxkj.com](https://zxwzys.xianmxkj.com) 已经可以直接打开。

**说明：** 仓库里的管理端**不包含**可直接运行的 `node_modules`。克隆或下载后，在 **`admin`** 目录下**必须先执行一次** `npm install`，再启动开发命令。用户端、医生端用 HBuilderX 打开对应目录运行。这两个目录没有 `package.json`，不要在这里执行 `npm run dev`。

更细的点击步骤见 [docs](docs/服务端-运行教程.md)。建议先看服务端，再看管理端，然后看用户端和医生端。

### **4.1 服务端**

安装 **JDK 8**、**Maven**、**MySQL**（5.7 或 8.0，字符集 `utf8mb4`）。新建数据库 `zxwz`，导入 [`server/db/zxwz.sql`](server/db/zxwz.sql)。这一份脚本里已经包含用户、医生、医院、科室、问诊订单、商城等表和初始数据，但不会自动建库。

[`server/src/main/resources/application.yml`](server/src/main/resources/application.yml) 里 `spring.profiles.active` 当前是 **`prod`**，实际连库读的是 [`application-prod.yml`](server/src/main/resources/application-prod.yml)。把其中的地址、`username`、`password` 改成你自己的 MySQL。库名如果不用 `zxwz`，这里的库名要一起改。仓库里的这份配置指向的是远程库，启动前请改成你自己的库，不要沿用文件里的账号。

Redis **默认关闭**。`application.yml` 里 `spring.redis.open` 和 `sqx.redis.open` 都是 `false`，不启 Redis 也能启动。只有你把这两处改成 `true`，才需要本机 Redis。

在 `server` 目录用 Maven 启动，或用 IDEA 运行启动类 `com.sqx.SqxApplication`。默认 **端口 7159**，上下文路径 **`/sqx_fast`**。控制台出现「陪诊项目启动成功」即表示起来了。接口文档为 `http://127.0.0.1:7159/sqx_fast/swagger-ui.html`。

导入脚本后，`sys_user` 里有一条用户名 `admin` 的管理员。密码以哈希存在脚本里，仓库没有写明文。这是后台登录账号，不是 MySQL 的 root 密码。

### **4.2 管理端**

安装 **Node.js 18** 或更高版本。进入 `admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd admin
npm install
npm run dev
```

开发服务端口是 **8001**。浏览器打开 `http://127.0.0.1:8001`，窗口标题为「在线问诊系统」。

本机联调时，把 [`admin/config/index.js`](admin/config/index.js) 里 `proxyTable` 的 `target` 改成 `http://127.0.0.1:7159/sqx_fast/`。仓库里现在写的是线上地址 `https://zxwzadmin.xianmxkj.com/sqx_fast/`，不改的话，本地页面连的仍是线上接口。文件里注释掉的 `http://127.0.0.1/sqx_fast/` 没有端口，不要直接启用。`pathRewrite` 会去掉路径里的 `/sqx_fast`，`target` 末尾要保留 `/sqx_fast/`。只有你把服务端端口改掉，才需要改这个地址。页面技术是 **Vue 2.5.16**、**Element UI 2.8.2**、**Webpack 3.6.0**。

### **4.3 用户端**

安装 **HBuilderX**。用「文件 → 打开目录」选中 **`user`** 这一层（里面能看到 `pages.json`、`manifest.json`），不要选整个四端根目录。然后「运行 → 运行到浏览器」。

`user` 目录没有 `package.json`，不能用 `npm run dev:h5` 启动。

浏览器打开后，顶部标题是「在线问诊」，底部应能看到 **首页、商城、消息、我的**。

接口地址在 [`user/common/config.js`](user/common/config.js)，当前指向线上：

- 接口：`https://zxwz.xianmxkj.com/sqx_fast`
- 聊天：`wss://zxwz.xianmxkj.com/wss/`

要连本机服务端时，把这两处改成 `http://127.0.0.1:7159/sqx_fast`，WebSocket 改成 `ws://127.0.0.1:7159/sqx_fast/`。文件里注释掉的是局域网地址，改的时候两处一起改，避免一个走线上、一个走本机。

界面组件是 **uView Plus 3.3.55**。页面使用 Vue 3。

微信小程序需安装微信开发者工具，并在 `manifest.json` 里换成你自己的小程序 AppId。实时音视频使用腾讯云 TRTC 插件，真机通话前需要自己的 SDK 配置。

### **4.4 医生端**

同样用 **HBuilderX** 打开 **`doctor`** 这一层，不要和 `user` 混在一个工程里。然后「运行 → 运行到浏览器」。

`doctor` 目录没有 `package.json`，不能用 `npm run dev` 启动。

浏览器打开后，顶部标题是「医生工作台」，底部应能看到 **工作台、消息、我的**。

接口地址在 [`doctor/common/config.js`](doctor/common/config.js)，当前指向线上：

- 接口：`https://zxwzys.xianmxkj.com/sqx_fast`
- 聊天：`wss://zxwzys.xianmxkj.com/wss/`

连本机时，改成 `http://127.0.0.1:7159/sqx_fast` 和 `ws://127.0.0.1:7159/sqx_fast/`。医生端和用户端各有一份配置，两处都要改，否则一边连本机、一边仍走线上。

界面同样是 **uView Plus 3.3.55**，Vue 3。微信小程序 AppId 和 TRTC 配置写在医生端自己的 `manifest.json` 里。

## **5. 文档**

| 文档 | 内容 |
|---|---|
| [服务端运行教程](docs/服务端-运行教程.md) | 安装 JDK、建库 `zxwz`、导入脚本、改配置、怎样算启动成功 |
| [管理端运行教程](docs/管理端-运行教程.md) | 安装 Node、把代理改到本机 `7159`、`npm run dev`、登录后台 |
| [用户端运行教程](docs/用户端-运行教程.md) | 用 HBuilderX 打开 `user`，切换线上或本机接口 |
| [医生端运行教程](docs/医生端-运行教程.md) | 用 HBuilderX 打开 `doctor`，切换线上或本机接口 |
| [服务端功能说明](docs/服务端-功能说明.md) | 端口、登录方式、问诊、医院、订单、消息、支付各自做什么 |
| [管理端功能说明](docs/管理端-功能说明.md) | 左侧菜单、医生审核、医院、订单、商城每个页面能做什么 |
| [用户端功能说明](docs/用户端-功能说明.md) | 四个底部栏目、快速问诊、商城、消息和我的 |
| [医生端功能说明](docs/医生端-功能说明.md) | 工作台、接诊、消息、认证、收入和我的 |

## **6. 目录结构**

```text
.
├── server/                  服务端。Spring Boot，启动类 com.sqx.SqxApplication
│   ├── db/
│   │   └── zxwz.sql
│   └── src/main/
│       ├── java/com/sqx/   启动类与业务模块（问诊、医院、医生、患者、订单、支付、消息等）
│       └── resources/      application.yml、application-prod.yml
├── admin/                   管理端。Vue 2 + Element UI + Webpack，开发端口 8001
├── user/                    用户端。uni-app（Vue 3），应用名「在线问诊」
├── doctor/                  医生端。uni-app（Vue 3），工作台、消息、我的
├── docs/                    四端运行教程和功能说明，移动端预览图在 docs/images
├── LICENSE
└── README.md
```

## **7. 核心特性与技术栈**

### **7.1 产品能力**

**用户端**

- **首页**：选城市，搜索「输入疾病、科室、医生、医院搜索」，看轮播。入口有快速问诊、找医院、找科室，并按综合推荐、科室、价格筛选医生。
- **问诊**：图文、电话、语音、视频四种咨询。医生详情可看评价，下单前填写患者信息。语音和视频走腾讯云 TRTC。
- **医院与科室**：医院列表、医院详情、科室列表。
- **商城**：底部「商城」进入，搜索商品、看分类、管理收货地址和下单。
- **消息**：搜索联系人、系统通知和聊天。这一页在底部栏目里。
- **我的**：登录、我的关注、我的咨询、优惠券、会员、问诊订单（待支付、待问诊、问诊中、已取消）、医生入驻、客服中心、邀请好友、患者信息、帮助中心、意见反馈、设置中心。分成开关打开时还有我的分销。

**医生端**

- **工作台**：登录或去认证，查看待接诊、问诊中、已结束，以及昨日好评、中差评和昨日收益。
- **消息**：按患者姓名、疾病搜索，看系统通知和聊天。聊天里可以进入开处方。
- **我的**：上线接单开关、患者总数、我的评价、我的粉丝、会员、收入结算（账户余额、提现记录、收益明细）、资质认证、客服中心、邀请好友、服务设置、帮助中心、意见反馈、设置中心。
- **问诊处理**：我的问诊、我的预约、我的患者。

**管理端**

- **医疗资料**：用户列表、医生管理、医院管理、科室列表、患者列表、病情档案。
- **问诊与交易**：订单中心、咨询记录、聊天会话、财务中心、评价中心。
- **商城**：商品分类、商品管理、自营订单、优惠券、地址管理。
- **运营与系统**：首页装修、会员配置、消息中心、帮助中心、管理员、角色、菜单。微信、支付宝、短信参数在系统配置里填写。数字来自自己的数据库。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端。按 `pom.xml` 使用 JDK 8 |
| 框架 | **Spring Boot** | **2.6.11** | 提供接口，端口 `7159`，路径 `/sqx_fast` |
| 构建 | **Maven** | 3.6 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 5.7 或 8.0 | 业务数据。库名 `zxwz`，脚本是 `db/zxwz.sql` |
| 数据库访问 | **MyBatis-Plus** | 3.2.0 | 读写表 |
| 连接池 | **Druid** | 1.1.13 | 管理数据库连接 |
| 缓存 | **Redis** | 可选 | 配置里默认关闭。改成开启后才连接本机 Redis |
| 管理端登录 | **Apache Shiro** | 1.10.1 | 后台账号、角色、菜单权限，登录页带图片验证码 |
| 用户端登录 | **JWT** | 请求头 `token` | 用户和医生登录后的凭证，配置在 `application.yml` |
| 实时音视频 | **腾讯云 TRTC** | SDK 3.1.918 | 语音、视频问诊 |
| 接口文档 | **Swagger** | 2.7.0 | 浏览器打开 `swagger-ui.html` 查看接口 |
| 对象存储 | **阿里云 OSS**、**七牛** | OSS SDK 3.4.0 | 可选。密钥在系统配置或云存储配置里填写 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18 及以上 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | 2.5.16 | 后台每一个页面 |
| 构建 | **Webpack** | 3.6.0 | 开发时热更新，默认端口 `8001` |
| 界面组件 | **Element UI** | 2.8.2 | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | 3.0.1 | 登录页和各业务页的地址 |
| 状态 | **Vuex** | 3.0.1 | 记住登录状态 |
| 请求 | **Axios** | 0.17.1 | 把操作发给服务端 |

### **7.4 用户端与医生端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app**（Vue 3） | Vue 3 | 同一套页面可运行到浏览器、微信小程序 |
| 开发工具 | **HBuilderX** | 正式版 | 分别打开 `user`、`doctor` 目录，运行到 Chrome 或微信开发者工具 |
| 界面组件 | **uView Plus** | 3.3.55 | 按钮、输入框、轮播、弹窗。不负责付款 |
| 用户端 | 在线问诊 | 见 `user/manifest.json` | 底部栏目：首页、商城、消息、我的 |
| 医生端 | 在线问诊 | 见 `doctor/manifest.json` | 底部栏目：工作台、消息、我的 |
| 音视频 | **腾讯云 TRTC** | uni-app 插件 | App 端语音、视频通话 |
| 微信小程序 | 微信开发者工具 | 可选 | 要自己的小程序 AppId 才能真机预览 |

## **8. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 排查。短信、微信、支付宝、腾讯云 TRTC 等密钥需要自行申请，并在管理端系统配置或对应配置文件中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
