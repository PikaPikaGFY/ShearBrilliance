# ShearBrilliance 插件安装指南

## 系统要求

- Minecraft 服务器版本：1.21+
- 服务器类型：Paper/Spigot
- Java 版本：17+

## 安装步骤

1. **下载插件**
   - 从 `build/libs/` 目录获取 `shearBrilliance-1.0-SNAPSHOT.jar` 文件

2. **安装到服务器**
   - 将 JAR 文件复制到服务器的 `plugins` 文件夹
   - 重启服务器或使用 `/reload` 命令

3. **验证安装**
   - 在服务器控制台中应该看到：
     ```
     [INFO] ShearBrilliance plugin enabled!
     [INFO] This plugin will automatically trigger the 'Shear Brilliance' advancement when players shear wolf armor.
     ```

## 使用方法

### 玩家操作
1. 驯服一只狼
2. 给狼装备狼铠（使用犰狳鳞甲）
3. 手持剪刀
4. 右键点击已装备狼铠的狼
5. 插件会自动触发"华丽一剪"成就

### 管理员命令
- 插件无需特殊命令，完全自动化运行

## 故障排除

### 常见问题

**Q: 插件没有触发成就**
A: 检查以下条件：
- 狼必须被玩家驯服
- 狼必须装备了狼铠（有项圈颜色）
- 玩家必须使用剪刀
- 服务器版本必须支持该成就

**Q: 控制台显示警告信息**
A: 这通常意味着成就ID不存在，请检查：
- 服务器版本是否支持"华丽一剪"成就
- 成就ID是否正确：`minecraft:husbandry/shear_brilliance`

**Q: 插件无法加载**
A: 检查：
- Java版本是否兼容
- 服务器类型是否为Paper/Spigot
- 插件文件是否完整

## 日志信息

插件会在控制台输出以下信息：
- 启动/关闭消息
- 成就触发成功消息
- 错误和警告信息

## 技术支持

如果遇到问题，请检查：
1. 服务器日志中的错误信息
2. 插件版本与服务器版本的兼容性
3. 成就系统是否正常工作 