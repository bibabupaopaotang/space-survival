# Space Survival - 太空生存卡牌游戏

🚀 一款基于 LibGDX 开发的单机卡牌生存游戏

## 游戏简介

玩家管理一个 3-5 人的宇航员小队，在陌生星球上生存。通过卡牌系统进行探索、采集、建造和研究，最终达成不同结局。

## 核心特色

- 🃏 **卡牌驱动**：所有操作通过卡牌完成
- 👥 **多角色管理**：同时管理多个船员的需求和行动
- 🌍 **探索系统**：5 种不同环境，各有特色和资源
- 📊 **生存模拟**：饥饿、口渴、氧气、健康、压力多重需求
- 🎯 **多结局**：救援、逃离、殖民等多种结局

## 技术栈

- **框架**: LibGDX 1.11.0
- **语言**: Java 8+
- **平台**: Desktop (Windows/Mac/Linux), Android
- **构建工具**: Gradle

## 项目结构

```
space-survival/
├── core/              # 核心游戏逻辑（跨平台）
│   └── src/main/java/com/spacesurvival/
│       ├── card/      # 卡牌系统
│       ├── player/    # 船员系统
│       ├── world/     # 地图和地点
│       ├── system/    # 游戏管理
│       └── SpaceSurvivalGame.java
├── desktop/           # 桌面端启动器
├── android/           # Android 端启动器
└── assets/            # 游戏资源
```

## 快速开始

### 环境要求

- JDK 8 或更高版本
- IntelliJ IDEA（推荐）或 Eclipse
- Gradle 7.0+

### 运行桌面版

```bash
# 克隆项目
git clone <repository-url>
cd space-survival

# 运行桌面端
./gradlew desktop:run
```

### 导入 IDEA

1. 打开 IntelliJ IDEA
2. File → Open → 选择项目根目录
3. 等待 Gradle 同步完成
4. 运行 `desktop/src/main/java/com/spacesurvival/DesktopLauncher.java`

## 游戏操作

### 基本流程

1. **抽牌阶段**：每回合自动抽取 10 张卡牌到公共池
2. **分配阶段**：点击卡牌分配给船员执行行动
3. **结算阶段**：点击"结束回合"进行需求结算

### 卡牌类型

| 类型 | 说明 | 示例 |
|------|------|------|
| 资源卡 | 直接获得资源 | 氧气罐、压缩水、能量棒 |
| 行动卡 | 执行各种行动 | 探索、采集、建造、研究 |
| 装备卡 | 永久增益 | 工具、武器、防护服 |

### 船员需求

| 需求 | 消耗/回合 | 过低后果 |
|------|----------|----------|
| 饥饿 | -5 | 健康 -1/回合 |
| 口渴 | -8 | 健康 -2/回合 |
| 氧气 | -10 | 健康 -5/回合 |
| 电力 | -15 (基地) | 设备停用 |

## 开发计划

### Phase 1 (已完成) ✅
- [x] 核心卡牌系统
- [x] 船员需求系统
- [x] 基础地图和地点
- [x] 桌面端可运行 Demo

### Phase 2 (进行中) 🚧
- [ ] 完整 250 张卡牌实现
- [ ] 科技树系统
- [ ] 事件系统
- [ ] 存档系统

### Phase 3 (计划中) 📋
- [ ] 美术资源优化
- [ ] 音效和音乐
- [ ] Android 打包
- [ ] 多结局实现

## 卡牌系统示例

目前已实现的卡牌类：

```java
// 资源卡
ResourceCard card = new ResourceCard("r1", "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON);

// 行动卡
ActionCard card = new ActionCard("a1", "表面扫描", "发现附近资源点", "explore", 1, 10, Rarity.COMMON);

// 装备卡
EquipmentCard card = new EquipmentCard("e1", "基础工具组", "制作效率 +10%", "tool", 10, Rarity.COMMON);
```

## 贡献指南

欢迎提交 Issue 和 Pull Request！

## 许可证

MIT License

## 联系方式

- GitHub Issues
- Email: your-email@example.com

---

**当前版本**: 0.1.0 (Alpha Demo)
**最后更新**: 2026-04-07
