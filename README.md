# Enterprise Android Automotive OS

大型车企商用级 Android Automotive 项目

## 项目架构

本项目采用模块化架构，遵循 Clean Architecture 和 MVVM 设计模式。

### 模块结构

```
automotive/
├── app/                          # 主应用模块
├── shared/                       # 共享媒体服务模块
├── core/                         # 核心模块
│   ├── common/                   # 通用工具和基础类
│   ├── data/                     # 数据层（Repository, DataSource）
│   ├── domain/                   # 业务逻辑层（UseCase, Model）
│   └── ui/                       # UI 组件和主题
└── feature/                      # 功能模块
    ├── media/                    # 媒体播放功能
    ├── navigation/               # 导航功能
    └── settings/                 # 设置功能
```

## 技术栈

### 核心技术
- **Kotlin** - 主要开发语言
- **Jetpack Compose** - 现代化 UI 框架
- **Coroutines & Flow** - 异步编程
- **Hilt** - 依赖注入

### Android Automotive
- **Car App Library** - 车载应用框架
- **Media3** - 媒体播放
- **MediaSession** - 媒体会话管理

### 架构组件
- **ViewModel** - UI 状态管理
- **Navigation** - 导航管理
- **Room** - 本地数据库
- **Retrofit** - 网络请求

### 工具库
- **Timber** - 日志管理
- **Coil** - 图片加载
- **OkHttp** - HTTP 客户端

## 开发环境要求

- Android Studio Ladybug | 2024.2.1 或更高版本
- JDK 17
- Android SDK 36
- Kotlin 2.1.0

## 构建项目

```bash
# 克隆项目
git clone <repository-url>

# 构建 Debug 版本
./gradlew assembleDebug

# 构建 Release 版本
./gradlew assembleRelease

# 运行测试
./gradlew test

# 运行 Android 测试
./gradlew connectedAndroidTest
```

## 模块说明

### Core 模块

#### core:common
- 通用工具类
- Result 封装
- Coroutine Dispatchers
- 基础扩展函数

#### core:data
- Repository 实现
- 数据源（本地/远程）
- 数据库实体
- API 服务

#### core:domain
- Use Cases（业务逻辑）
- Domain Models
- Repository 接口

#### core:ui
- Compose 主题
- 通用 UI 组件
- 设计系统

### Feature 模块

#### feature:media
- 媒体播放器
- 播放列表管理
- 媒体控制

#### feature:navigation
- 地图导航
- 路线规划
- 位置服务

#### feature:settings
- 应用设置
- 用户偏好
- 系统配置

## 代码规范

- 遵循 Kotlin 官方编码规范
- 使用 Detekt 进行静态代码分析
- 使用 KtLint 进行代码格式化
- 所有公共 API 必须有文档注释

## 测试策略

- 单元测试：业务逻辑和 ViewModel
- 集成测试：Repository 和数据源
- UI 测试：Compose UI 组件

## 性能优化

- 使用 Baseline Profiles
- R8 代码混淆和优化
- 图片资源优化
- 启动时间优化

## 安全性

- ProGuard/R8 混淆
- 网络安全配置
- 数据加密存储
- 权限最小化原则

## 持续集成

- GitHub Actions / GitLab CI
- 自动化测试
- 代码质量检查
- 自动化发布

## 许可证

Copyright © 2024 Enterprise Automotive. All rights reserved.

## 联系方式

- 技术支持：support@example.com
- 项目主页：https://github.com/example/automotive
