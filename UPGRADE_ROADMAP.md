# 项目升级路线图

## 当前状态
- ✅ 基础 Android Automotive 项目
- ✅ Kotlin 支持
- ✅ 基本的 Activity 和布局
- ✅ Shared 模块（媒体服务）

## 升级计划

### 阶段 1: 稳定基础 (当前)
**目标**: 确保项目能够成功编译和运行

**任务**:
- [x] 修复 Gradle 配置冲突
- [ ] 验证应用可以在 AAOS 模拟器上运行
- [ ] 确认基本功能正常

### 阶段 2: 添加 Jetpack Compose
**目标**: 引入现代化 UI 框架

**步骤**:
1. 在 `app/build.gradle.kts` 中添加 Compose 依赖
```kotlin
buildFeatures {
    compose = true
}

composeOptions {
    kotlinCompilerExtensionVersion = "1.5.15"
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.3")
}
```

2. 创建 Compose 主题
3. 逐步迁移 UI 到 Compose

### 阶段 3: 集成 Hilt 依赖注入
**目标**: 添加依赖注入框架

**步骤**:
1. 在根 `build.gradle.kts` 确保 Hilt 插件可用
2. 在 `app/build.gradle.kts` 应用 Hilt 插件
```kotlin
plugins {
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

dependencies {
    implementation("com.google.dagger:hilt-android:2.54")
    ksp("com.google.dagger:hilt-android-compiler:2.54")
}
```

3. 创建 Application 类并添加 `@HiltAndroidApp`
4. 在 MainActivity 添加 `@AndroidEntryPoint`

### 阶段 4: 模块化架构
**目标**: 实现 Clean Architecture

**模块结构**:
```
core/
├── common/      # 通用工具和基础类
├── data/        # 数据层
├── domain/      # 业务逻辑层
└── ui/          # UI 组件库

feature/
├── media/       # 媒体功能
├── navigation/  # 导航功能
└── settings/    # 设置功能
```

**步骤**:
1. 创建 core 模块
   - 添加 Result 封装
   - 添加 Coroutine Dispatchers
   - 添加通用扩展函数

2. 创建 feature 模块
   - 每个功能独立模块
   - 遵循 MVVM 模式
   - 使用 Use Case 封装业务逻辑

3. 配置模块依赖关系

### 阶段 5: 数据层实现
**目标**: 添加数据持久化和网络请求

**技术栈**:
- Room: 本地数据库
- Retrofit: 网络请求
- DataStore: 轻量级存储

**步骤**:
1. 添加 Room 数据库
2. 实现 Repository 模式
3. 添加网络层（如需要）
4. 实现数据缓存策略

### 阶段 6: Android Automotive 特性
**目标**: 充分利用 AAOS 平台能力

**功能**:
- Media3 集成（媒体播放）
- Car App Library（车载 UI）
- 语音控制支持
- 驾驶模式优化

**步骤**:
1. 集成 Media3 ExoPlayer
2. 实现 MediaSession
3. 添加车载通知
4. 优化大屏幕布局

### 阶段 7: 测试和质量保证
**目标**: 确保代码质量和稳定性

**任务**:
- 单元测试（ViewModel, UseCase, Repository）
- UI 测试（Compose UI Test）
- 集成测试
- 性能测试
- 代码覆盖率 > 80%

**工具**:
- JUnit
- Mockito / MockK
- Espresso
- Compose UI Test

### 阶段 8: CI/CD 和发布
**目标**: 自动化构建和部署

**任务**:
- 配置 GitHub Actions / GitLab CI
- 自动化测试
- 代码质量检查（Detekt, KtLint）
- 自动化发布流程

## 技术债务管理

### 需要解决的问题
1. Kotlin 插件冲突
   - 原因: AGP 9.1.0 与 Kotlin 2.1.0 的兼容性问题
   - 解决方案: 等待 AGP 更新或降级 Kotlin 版本

2. Compose 集成
   - 需要正确配置 Kotlin Compiler Extension

3. Hilt 集成
   - 需要在 Android 插件之后应用

## 最佳实践

### 代码组织
```kotlin
feature/media/
├── data/
│   ├── repository/
│   ├── datasource/
│   └── model/
├── domain/
│   ├── usecase/
│   ├── model/
│   └── repository/
└── ui/
    ├── screen/
    ├── component/
    └── viewmodel/
```

### 命名规范
- ViewModel: `*ViewModel`
- UseCase: `*UseCase`
- Repository: `*Repository`
- Screen: `*Screen`

### Git 工作流
- main: 生产环境
- develop: 开发环境
- feature/*: 功能分支
- bugfix/*: 修复分支

## 参考资源

### 官方文档
- [Android Automotive OS](https://source.android.com/devices/automotive)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Hilt](https://dagger.dev/hilt/)
- [Clean Architecture](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)

### 示例项目
- [Now in Android](https://github.com/android/nowinandroid)
- [Compose Samples](https://github.com/android/compose-samples)

## 时间估算

- 阶段 1: 1-2 天
- 阶段 2: 3-5 天
- 阶段 3: 2-3 天
- 阶段 4: 1-2 周
- 阶段 5: 1-2 周
- 阶段 6: 2-3 周
- 阶段 7: 1-2 周
- 阶段 8: 3-5 天

**总计**: 约 2-3 个月（根据团队规模和经验调整）

## 注意事项

1. **渐进式升级**: 不要一次性改动太多，每个阶段完成后进行充分测试
2. **向后兼容**: 确保升级不影响现有功能
3. **文档同步**: 及时更新文档和注释
4. **代码审查**: 所有改动都需要经过 Code Review
5. **性能监控**: 关注每次升级对性能的影响
