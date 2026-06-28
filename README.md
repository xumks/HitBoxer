# HitBoxer

HitBoxer 是一个基于 Android 原生 Java 开发的设备管理应用，主要用于设备资料维护、设备保养、设备维修、备品管理和设备总览等场景。

## 项目截图

| 设备总览 | 设备维修 |
| --- | --- |
| ![设备总览](docs/screenshots/overview.png) | ![设备维修](docs/screenshots/maintain.png) |

## 功能模块

- 设备总览：展示设备相关概览信息。
- 设备资料：维护设备基础资料、品牌、型号、名称、类型、电压、生产商等信息。
- 设备保养：管理保养计划、保养项目和保养记录。
- 设备维修：记录故障处理、维修步骤和维修详情。
- 备品管理：管理备品资料、备品查询和备品消耗记录。
- 协议与说明：包含隐私协议、服务协议、使用方法、版本信息等页面。

## 技术栈

- 开发语言：Java
- 构建工具：Gradle
- Android Gradle Plugin：8.0.2
- Compile SDK：34
- Min SDK：21
- Target SDK：34
- 本地数据库：Room
- 图片加载：Glide
- 图片选择：PictureSelector
- 图表组件：hellocharts
- 下拉刷新：SmartRefreshLayout
- 统计 SDK：友盟 SDK

## 项目结构

```text
HitBoxer/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/hitboxer/
│   │   │   ├── info/          # 设备资料与基础信息
│   │   │   ├── maintenance/   # 设备保养
│   │   │   ├── maintain/      # 设备维修
│   │   │   ├── overview/      # 设备总览
│   │   │   ├── spares/        # 备品管理
│   │   │   ├── model/         # 数据模型
│   │   │   ├── model/db/      # Room 数据库与 DAO
│   │   │   ├── util/          # 工具类
│   │   │   └── view/          # 自定义视图与通用弹窗
│   │   ├── res/               # 布局、图片、动画、字符串等资源
│   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
├── gradlew
└── gradlew.bat
```

## 环境要求

- Android Studio
- JDK 17 或与 Android Gradle Plugin 8.0.2 兼容的 JDK
- Android SDK Platform 34
- 已连接 Android 真机或已启动模拟器

## 构建项目

在项目根目录执行：

```powershell
.\gradlew.bat :app:assembleDebug
```

构建成功后，Debug APK 输出路径为：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 安装运行

查看已连接设备：

```powershell
adb devices
```

安装 Debug APK：

```powershell
adb install -r .\app\build\outputs\apk\debug\app-debug.apk
```

启动应用：

```powershell
adb shell am start -n com.example.hitboxer/.GuideActivity
```

也可以直接执行 Gradle 安装任务：

```powershell
.\gradlew.bat :app:installDebug
```

## 应用信息

- 应用名称：HitBoxer
- applicationId：`com.example.hitboxer`
- 启动页：`com.example.hitboxer.GuideActivity`
- 主页面：`com.example.hitboxer.MainActivity`
- 当前版本：`1.9`

## 权限说明

应用声明了以下主要权限：

- 网络访问：`INTERNET`、`ACCESS_NETWORK_STATE`、`ACCESS_WIFI_STATE`
- 存储访问：`READ_EXTERNAL_STORAGE`、`WRITE_EXTERNAL_STORAGE`、`MANAGE_EXTERNAL_STORAGE`
- 设备状态：`READ_PHONE_STATE`

## 当前注意事项

当前源码构建时可能会因为缺少部分 `mipmap` 图片资源导致 AAPT 资源链接失败，例如：

- `mipmap/info_checked`
- `mipmap/info_unchecked`
- `mipmap/maintain_checked`
- `mipmap/maintain_unchecked`
- `mipmap/maintenance_checked`
- `mipmap/maintenance_unchecked`
- `mipmap/overview_checked`
- `mipmap/overview_unchecked`
- `mipmap/spares_checked`
- `mipmap/spares_unchecked`
- `mipmap/arrow_left`
- `mipmap/arrow_bottom`
- `mipmap/edit`

如果需要从源码重新构建，请先补齐上述资源，或修改对应 XML/布局文件中的资源引用。

## 常用命令

```powershell
# 清理构建产物
.\gradlew.bat clean

# 构建 Debug 包
.\gradlew.bat :app:assembleDebug

# 安装 Debug 包到设备
.\gradlew.bat :app:installDebug

# 运行单元测试
.\gradlew.bat :app:test
```

## Release 说明

`app/build.gradle` 中已配置 Release 混淆、资源压缩和 Zipalign：

```groovy
release {
    minifyEnabled true
    zipAlignEnabled true
    shrinkResources true
    proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
}
```

签名配置目前处于注释状态，如需生成正式包，请根据实际证书信息启用并完善 `signingConfigs`。
