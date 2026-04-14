# X浏览器 (XBrowser) — 逆向工程项目

> 本项目由原始 APK（`xbrowser.apk` v3.8.5）经 **jadx 反编译**还原而来，供学习研究使用。
> X浏览器体积极小（约 1.5MB），无 Native 加固壳，是学习 Android 逆向的绝佳入门素材。

---

## 一、APK 基本信息

| 字段 | 值 |
|------|----|
| 包名 | `com.xbrowser.play`（代码包名：`com.mmbox.xbrowser`） |
| 版本 | 3.8.5 (671) |
| 最低 SDK | 21 (Android 5.0) |
| 目标 SDK | 31 (Android 12) |
| 加固方案 | **无**（可直接 jadx 反编译） |
| Application 类 | `com.mmbox.xbrowser.Browser` |
| 主 Activity | `com.mmbox.xbrowser.BrowserActivity` |
| 数据统计 | 友盟 (UMENG) + Flurry |
| APK 大小 | 约 1.5MB |

---

## 二、APK 反编译流程

### 1. 准备工具

| 工具 | 用途 | 安装 |
|------|------|------|
| `jadx` | 反编译 DEX → Java 源码 | `brew install jadx` |
| `apktool` | 提取资源、`AndroidManifest.xml` | `brew install apktool` |
| `adb` | 与设备交互 | Android SDK 自带 |

> **注意**：jadx 需要 Java 17+。执行前设置：
> ```bash
> export JAVA_HOME=/Users/pengjunlong/Library/Java/JavaVirtualMachines/azul-17.0.17/Contents/Home
> ```

### 2. 初步分析 APK（判断是否有加固）

```bash
# 1. apktool 解包，查看 lib/ 目录和 Application 类名
apktool d xbrowser.apk -o apktool_out

# 判断加固特征：
# ✅ 无 lib/ 目录 → 无 Native 壳
# ✅ Application = com.mmbox.xbrowser.Browser（正常业务类）→ 无 Java 壳
# ✅ 无加密 assets → 可直接反编译
ls apktool_out/lib/     # 不存在 → 确认无 Native 壳
cat apktool_out/AndroidManifest.xml | grep "android:name.*Application"
```

X浏览器**无任何加固**，与神奇磁力（娜迦 Shella 4.5.3.9 加固）相比，反编译难度极低：

| 对比项 | X浏览器 | 神奇磁力 |
|--------|---------|---------|
| 加固类型 | 无 | 娜迦 Shella 4.5.3.9 |
| 需要 Frida 脱壳 | ❌ | ✅ |
| jadx 直接可用 | ✅ | ❌（需先脱壳） |
| 类名混淆程度 | 中（方法名/字段名混淆） | 高（类名+方法名均混淆） |

### 3. jadx 反编译

```bash
export JAVA_HOME=/Users/pengjunlong/Library/Java/JavaVirtualMachines/azul-17.0.17/Contents/Home

# 反编译，启用反混淆（--deobf 将混淆的短名称重命名为可读形式）
jadx --deobf --deobf-min 2 --show-bad-code \
    xbrowser.apk \
    -d xbrowser_decompiled/

# 结果：
# xbrowser_decompiled/sources/   ← Java 源码（669 个类）
# xbrowser_decompiled/resources/ ← 资源文件（res/ + assets/ + AndroidManifest.xml）
```

### 4. 导入项目

```bash
# Java 源码
cp -r xbrowser_decompiled/sources/.  app/src/main/java/

# 资源文件
cp -r xbrowser_decompiled/resources/res/.     app/src/main/res/
cp -r xbrowser_decompiled/resources/assets/.  app/src/main/assets/

# AndroidManifest
cp xbrowser_decompiled/resources/AndroidManifest.xml  app/src/main/
```

---

## 三、项目结构

```
app/src/main/
├── java/
│   ├── com/mmbox/xbrowser/          ← 业务源码（15 个类，核心）
│   │   ├── Browser.java             ← Application 入口，全局初始化
│   │   ├── BrowserActivity.java     ← 主 Activity（唯一 Activity）
│   │   ├── BrowserActivityDelegate.java  ← Activity 功能委托基类
│   │   ├── PhoneBrowserActivtyDelegate.java ← 手机端 UI 委托实现
│   │   ├── PadBrowserActivtyDelegate.java   ← 平板端 UI 委托实现
│   │   ├── BrowserFrameLayout.java  ← 自定义根布局（手势处理）
│   │   ├── BrowserControllerListener.java ← 控制器事件接口
│   │   ├── BrowserReceiver.java     ← 广播接收器
│   │   ├── SearchInBrowserActivity.java ← 文字选中后"在浏览器中搜索"
│   │   ├── controllers/             ← 页面控制器（核心架构）
│   │   │   ├── AbsBrowserController.java    ← 控制器抽象基类
│   │   │   ├── HomeBrowserController.java   ← 主页（快速拨号）控制器
│   │   │   └── WebViewBrowserController.java ← WebView 页面控制器
│   │   ├── provider/
│   │   │   └── BrowserProvider.java ← ContentProvider（书签/历史对外接口）
│   │   └── searchbox/
│   │       └── SuggestionInputView.java ← 搜索框输入控件（搜索建议）
│   ├── com/mmbox/widget/            ← 自定义 Widget 库
│   ├── com/xbrowser/play/           ← R.java（资源 ID）
│   ├── com/flurry/android/          ← Flurry 统计 SDK
│   ├── android/support/             ← Support 库兼容层
│   └── p000/                        ← 混淆依赖库（637 个类）
│       └── ...（核心业务逻辑、下载器、AdBlock 等均在此）
├── res/                             ← 资源文件（304 个）
│   ├── layout/                      ← 布局 XML（含手机/平板适配）
│   ├── drawable/                    ← 图标和背景
│   ├── values/                      ← 字符串、颜色、样式
│   ├── values-zh-rCN/               ← 中文本地化
│   ├── values-night/                ← 夜间模式颜色
│   └── xml/                         ← 网络安全配置等
└── assets/                          ← H5 页面资源（63 个文件）
    ├── setting.html                 ← 设置页（H5 实现）
    ├── adblock_setting.html         ← 广告过滤设置
    ├── bookmark.html                ← 书签页
    ├── history.html                 ← 历史记录页
    ├── download.html                ← 下载管理页
    ├── about.html                   ← 关于页面
    ├── app_default_conf.json        ← 应用默认配置
    ├── css/                         ← 页面样式
    ├── js/                          ← H5 与 Native 通信的 JS
    └── fonts/                       ← 字体文件（iconfont.ttf）
```

### 模块快速索引

| 想看什么 | 去哪里找 |
|---------|---------|
| Application 初始化 | `Browser.java` |
| 浏览器主界面逻辑 | `BrowserActivity.java` + `PhoneBrowserActivtyDelegate.java` |
| WebView 核心控制 | `controllers/WebViewBrowserController.java` |
| 主页快速拨号 | `controllers/HomeBrowserController.java` |
| 搜索框/搜索建议 | `searchbox/SuggestionInputView.java` |
| 书签/历史数据库 | `provider/BrowserProvider.java` |
| 设置页（H5） | `assets/setting.html` + `assets/js/` |
| AdBlock 规则 | `assets/adblock_setting.html` + `p000/` 中的过滤逻辑 |
| 下载管理 | `assets/download.html` + `p000/` 中的下载器 |

---

## 四、核心架构分析

### 4.1 整体架构：单 Activity + Controller 模式

X浏览器采用**极简单 Activity 架构**，整个应用只有 2 个 Activity：

```
BrowserActivity（主 Activity）
    │
    ├── BrowserActivityDelegate（委托模式）
    │   ├── PhoneBrowserActivtyDelegate  ← 手机适配
    │   └── PadBrowserActivtyDelegate    ← 平板适配
    │
    └── AbsBrowserController（页面控制器）
        ├── HomeBrowserController     ← 新标签页 / 快速拨号
        └── WebViewBrowserController  ← 实际浏览页（WebView）
```

**设计亮点**：
- 通过 **委托模式（Delegate）** 分离手机/平板 UI 逻辑，Activity 保持精简
- 通过 **Controller 模式** 管理多标签页，每个标签对应一个 Controller 实例
- 无 Fragment，无 Navigation 组件，极致轻量

### 4.2 H5 混合架构（关键特色）

X浏览器大量功能页面使用 **H5 实现**，通过 `JavascriptInterface` 与 Native 通信：

```
assets/setting.html          → Native 设置读写
assets/adblock_setting.html  → 广告规则管理
assets/bookmark.html         → 书签增删改查
assets/history.html          → 历史记录展示
assets/download.html         → 下载任务管理
assets/custom_rule.html      → 用户自定义 AdBlock 规则
assets/theme.html            → 主题切换
```

**通信示例**（JS 调用 Native）：
```javascript
// H5 页面内调用 Native Java 方法
window.mmbox.setSetting("key", "value");
window.mmbox.getBookmarks();
window.mmbox.openUrl("https://...");
```

这一设计使得**更新设置页无需更新 APK**，只需更新 H5 资源即可。

### 4.3 AdBlock 广告拦截实现

广告拦截是 X浏览器的核心功能之一：

```
广告请求拦截流程：

WebView.shouldInterceptRequest(url)
    │
    ├── p000/ 中的规则匹配引擎
    │   ├── 内置规则（assets/app_default_conf.json）
    │   ├── 在线订阅规则（EasyList 格式）
    │   └── 用户自定义规则（assets/user_ad_rule.html 编辑）
    │
    └── 命中规则 → 返回空响应（阻断请求）
        未命中   → 正常加载
```

可在 `assets/adblock_setting.html` 中查看规则配置界面的实现。

### 4.4 数据存储

| 数据类型 | 存储方式 | 访问入口 |
|---------|---------|---------|
| 书签 | SQLite（`BrowserProvider`） | `provider/BrowserProvider.java` |
| 历史记录 | SQLite（`BrowserProvider`） | `provider/BrowserProvider.java` |
| 应用配置 | SharedPreferences | `p000/` 中的配置管理类 |
| 下载记录 | SQLite | `p000/` 中的下载数据库 |
| 快速拨号 | SQLite / JSON | `controllers/HomeBrowserController.java` |

### 4.5 多标签页管理

```
BrowserActivity
    │
    └── 标签列表 List<AbsBrowserController>
        ├── tab[0]: HomeBrowserController   ← 初始新标签页
        ├── tab[1]: WebViewBrowserController ← 第一个网页
        ├── tab[2]: WebViewBrowserController ← 第二个网页
        └── ...

切换标签 → 隐藏当前 Controller 的 View，显示目标 Controller 的 View
关闭标签 → 从列表移除，销毁 WebView（防内存泄漏）
```

---

## 五、代码阅读指南

### 5.1 混淆说明

X浏览器的混淆程度介于"无混淆"和"强混淆"之间：

- **类名**：`com.mmbox.xbrowser.*` 业务类名**保留原名**（如 `BrowserActivity`、`BrowserProvider`）
- **`p000` 包**：637 个类，方法名被混淆为 `m621a()`、`m622b()` 等形式（jadx `--deobf` 后已重命名）
- **字段名**：`f530a`、`f531b` 等（jadx 反混淆后的命名）

### 5.2 阅读策略

1. **从 `BrowserActivity.java` 入手** — 这是应用的唯一入口，从 `onCreate` 开始追踪
2. **关注 `WebViewBrowserController`** — 所有网页浏览核心逻辑（URL 加载、拦截、注入）都在这里
3. **看 `assets/js/` 目录** — 理解 H5 与 Native 的 JS Bridge 协议
4. **jadx 反混淆技巧**：
   ```bash
   # --deobf 让 jadx 自动重命名混淆方法
   jadx --deobf --deobf-min 2 xbrowser.apk -d out/
   # 结果：m621a() 变成有语义的名称
   ```
5. **全局搜索关键字**：
   ```bash
   # 找 WebView 相关代码
   grep -rn "shouldInterceptRequest\|addJavascriptInterface\|loadUrl" app/src/main/java/ | grep "\.java:"

   # 找广告过滤逻辑
   grep -rn "adblock\|AdBlock\|filterUrl\|blockRequest" app/src/main/java/ | grep "\.java:"

   # 找下载相关
   grep -rn "DownloadManager\|startDownload\|download" app/src/main/java/ | grep "\.java:" | head -20
   ```

### 5.3 H5 页面调试技巧

assets 中的 H5 页面可以直接在浏览器打开预览（部分功能依赖 Native Bridge 会失效）：

```bash
# 用 Chrome 直接打开 assets 中的 H5 页面
open app/src/main/assets/setting.html
open app/src/main/assets/bookmark.html
```

真机调试：Chrome DevTools 可以远程调试 App 内的 WebView（需要 `WebView.setWebContentsDebuggingEnabled(true)`）。

---

## 六、与神奇磁力的技术对比

| 对比项 | X浏览器 | 神奇磁力 |
|--------|---------|---------|
| 加固 | 无 | 娜迦 Shella |
| APK 大小 | ~1.5MB | ~15MB |
| Activity 数量 | 2 | 15+ |
| 架构模式 | 单 Activity + Controller | MVP + MVVM |
| 核心功能 | WebView 浏览 + AdBlock | BT/磁力下载 + 播放 |
| 数据库 | SQLite（原生） | Realm + GreenDAO |
| Native so | 无 | libijkplayer / libmagicmagnetsdk 等 |
| 三方 SDK | 友盟 + Flurry | 迅雷 SDK + Bugly + Firebase + Tinker |
| H5 比例 | 高（设置/书签/历史均为 H5） | 低（纯 Native） |
| 混淆强度 | 中（类名保留，方法名混淆） | 高（类名+方法名均混淆） |

---

## 七、快速上手（新同学）

推荐按以下顺序阅读：

### 第 1 步：了解入口
```
Browser.java             ← Application，看全局初始化了哪些模块
BrowserActivity.java     ← 主 Activity，看 onCreate / 标签页管理
```

### 第 2 步：理解 Controller 模式
```
controllers/AbsBrowserController.java       ← 抽象控制器（接口定义）
controllers/HomeBrowserController.java      ← 新标签页逻辑
controllers/WebViewBrowserController.java   ← WebView 核心（最重要）
```

### 第 3 步：分析 WebView 扩展
```
# 搜索 WebView 关键 Hook 点：
grep -rn "shouldInterceptRequest\|shouldOverrideUrlLoading\|addJavascriptInterface" \
    app/src/main/java/ | grep "\.java:"
```

### 第 4 步：H5 功能页面
```
assets/setting.html          ← 设置页 H5 源码
assets/js/                   ← Native Bridge JS
assets/adblock_setting.html  ← AdBlock 配置
```

### 第 5 步：数据层
```
provider/BrowserProvider.java  ← 书签/历史 ContentProvider
assets/app_default_conf.json   ← 默认配置（搜索引擎/主页等）
```

---

## 八、常见问题

**Q: 为什么 `p000` 包有 637 个类，看不懂？**
> 这是混淆后的业务核心逻辑（下载器、AdBlock 引擎、配置管理、网络请求等）。
> 通过 `--deobf` 参数反混淆后，方法名会被重命名（`m621a` → 有语义名称）。
> 阅读时结合 `com.mmbox.xbrowser.*` 的调用关系来反推 `p000` 中各类的职责。

**Q: jadx 反编译时提示 5 个 error？**
> 属于正常现象，少量类因字节码特殊结构无法完美反编译。
> 这 5 个错误类通常是非业务核心代码，不影响整体阅读。

**Q: 为什么方法体是空的？**
> R8 内联优化导致部分短方法被内联到调用处，反编译时方法体丢失。
> 在 `BrowserActivity.java` 中很常见，可以忽略，重点看调用关系。

**Q: 如何找到广告过滤的核心实现？**
> 搜索 `shouldInterceptRequest` → 找到拦截入口 → 跟踪规则匹配方法。
> 关键词：`adblock`、`filterRequest`、`matchRule`（jadx 反混淆后的名称）。

**Q: H5 页面和 Native 如何通信？**
> 通过 `WebView.addJavascriptInterface()` 注入 Native 对象（如 `mmbox`）到 JS 环境。
> 搜索 `addJavascriptInterface` 可找到所有 Bridge 入口。

