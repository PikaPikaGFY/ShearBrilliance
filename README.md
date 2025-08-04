# ShearBrilliance - 华丽一剪成就插件

## 项目简介

这个插件解决了在Minecraft服务器中使用剪刀移除狼铠时无法触发"华丽一剪"成就的问题。插件会监听玩家使用剪刀移除狼铠的事件，并手动触发相应的成就。

## 功能特性

- ✅ **自动监听事件** - 监听剪刀移除狼铠事件
- ✅ **准确检测狼铠** - 使用正确的API方法检测狼是否装备了狼铠
- ✅ **手动触发成就** - 自动触发"华丽一剪"成就
- ✅ **静默运行** - 不会向玩家发送消息，只在控制台记录必要信息
- ✅ **错误处理** - 包含完善的异常处理机制
- ✅ **轻量级** - 不影响服务器性能

## 系统要求

- **Minecraft版本**: 1.21.7+
- **服务器类型**: Paper/Spigot
- **Java版本**: 17+
- **API版本**: 1.21

## 安装方法

### 1. 下载插件
从 `build/libs/` 目录获取 `shearBrilliance-1.0-SNAPSHOT.jar` 文件

### 2. 安装到服务器
1. 将JAR文件复制到服务器的 `plugins` 文件夹
2. 重启服务器或使用 `/reload` 命令

### 3. 验证安装
在服务器控制台中应该看到：
```
[INFO] ShearBrilliance plugin enabled!
```

## 使用方法

### 玩家操作
1. 驯服一只狼
2. 给狼装备狼铠（使用犰狳鳞甲）
3. 手持剪刀
4. 右键点击已装备狼铠的狼
5. 插件会自动触发"华丽一剪"成就

### 触发条件
- 玩家必须使用剪刀（Shears）
- 目标必须是狼（Wolf）
- 狼必须被玩家驯服
- 狼必须装备了狼铠

## 技术实现

### 事件监听
插件监听 `PlayerInteractEntityEvent` 事件，检查以下条件：
- 玩家手持物品是否为剪刀
- 交互实体是否为狼
- 狼是否被驯服且属于该玩家
- 狼是否装备了狼铠

### 狼铠检测
使用反射调用以下方法检测狼铠：
- `isWearingBodyArmor()` - 检查是否穿着身体护甲
- `getBodyArmorItem()` - 获取身体护甲物品

### 成就触发
当所有条件满足时，插件会手动授予"华丽一剪"成就：
- 成就ID: `minecraft:husbandry/remove_wolf_armor`
- 使用 `AdvancementProgress.awardCriteria()` 方法触发

## 版本信息

- **版本**: 1.0-SNAPSHOT
- **支持的Minecraft版本**: 1.21.7+
- **作者**: mczju
- **许可证**: MIT License

## 故障排除

### 常见问题

**Q: 插件没有触发成就**
A: 检查以下条件：
- 狼必须被玩家驯服
- 狼必须装备了狼铠
- 玩家必须使用剪刀
- 服务器版本必须支持该成就

**Q: 插件无法加载**
A: 检查：
- Java版本是否兼容（需要17+）
- 服务器类型是否为Paper/Spigot
- 插件文件是否完整

**Q: 控制台显示错误信息**
A: 这通常是正常的，插件会忽略不兼容的API调用

## 开发信息

### 项目结构
```
shearBrilliance/
├── src/main/java/mczju/shearBrilliance/
│   └── ShearBrilliance.java          # 主插件类
├── src/main/resources/
│   └── plugin.yml                    # 插件配置文件
├── build/libs/
│   └── shearBrilliance-1.0-SNAPSHOT.jar  # 可部署文件
├── build.gradle                      # 构建配置
├── README.md                         # 项目说明
└── INSTALLATION.md                   # 安装指南
```

### 构建方法
```bash
./gradlew build
```

### 开发环境
- **IDE**: IntelliJ IDEA / Eclipse
- **构建工具**: Gradle
- **Java版本**: 17+

## 更新日志

### v1.0-SNAPSHOT
- ✅ 实现基本的狼铠检测功能
- ✅ 添加成就触发机制
- ✅ 优化错误处理
- ✅ 移除调试日志，提升性能

## 贡献

欢迎提交Issue和Pull Request来改进这个插件！

## 许可证

本项目采用 MIT License 许可证。 