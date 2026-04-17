# Privacy-v4 (Godot Android 隐私政策启动页插件)

## 功能
- Android 启动时先进入 `PrivacyActivity`。
- 用户同意隐私政策后进入 `GodotApp`。
- 用户拒绝则退出。
- 同意状态通过 `SharedPreferences` 持久化。

## 目录结构
- `export_plugin.gd`：导出时把 Java 文件复制到 Android Gradle 构建目录，并注入 `PrivacyActivity` 到 Manifest。
- `Java/PrivacyActivity.java`：隐私弹窗和跳转逻辑。
- `plugin.cfg`：Godot 插件元数据。

## 安装与启用
1. 将插件放入项目：`res://addons/privacy-v4/`
2. 在 Godot 中打开：`Project -> Project Settings -> Plugins`
3. 启用 `Privacy-v4`
4. 安装 Android Gradle Build 模板（`Project -> Install Android Build Template`）
5. 打开 `Project -> Export...`，创建或选择 `Android` 导出预设
6. 在该预设里启用 `Gradle Build`（即 `gradle_build/use_gradle_build = true`）

## 必改项（隐私政策链接）
请修改 `Java/PrivacyActivity.java` 中：
- `PRIVACY_POLICY_URL = "https://your-privacy-policy-url"`

发布前请替换为你自己的真实隐私政策地址。

## build_directory 在 Godot 4.5 / 4.6 的差异
该插件根据导出预设的 `gradle_build/gradle_build_directory` 计算 Java 拷贝目标目录。

- Godot 4.5 常见 Java 目录：`<gradle_build_directory>/build/src/com/godot/game/`
- Godot 4.6 常见 Java 目录：`<gradle_build_directory>/build/src/main/java/com/godot/game/`

说明：
- 4.6 的 Android Gradle 工程结构更接近标准 Android Studio `src/main/java`。
- 如果你使用 4.6，且发现 `PrivacyActivity.java` 没有被复制到正确位置，请把插件中的目标目录改成 `build/src/main/java/com/godot/game/`。

## 验证
- 导出 Android 后，检查构建目录是否包含 `PrivacyActivity.java`。
- 启动 App：首次弹出隐私协议；同意后进入游戏；再次启动不再弹窗（除非清理应用数据）。
