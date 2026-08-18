# Dynamic Beat 动态节奏小游戏

一款基于 **Java Swing** 开发的节奏音乐游戏（玩法类似 osu! / 节奏大师）。玩家需要跟随音乐节奏，在音符下落到判定线时按下对应的按键，获得分数并积累连击（Combo）。

> English version: [README_EN.md](README_EN.md)

## 功能特性

- 🎵 **3 首内置歌曲**：Answer、Hold me、Smoking
- 🎚️ **两种难度**：简单（Easy）、困难（Hard）
- 🎮 **7 条按键轨道**：`S` `D` `F` `Space` `J` `K` `L`
- ✨ **多级判定**：Perfect / Great / Good / Early / Late / Miss
- 🏆 **分数与连击（Combo）系统**
- 🖼️ **图形化菜单界面**：开始、选歌、难度选择、返回等
- 🔊 **背景音乐与按钮音效**（通过 JLayer 库播放 MP3）

## 目录结构

```
Dynamic_Beat/
├── src/                          # 源码与资源
│   ├── Dynamic_beat/             # Java 源码（包 Dynamic_beat）
│   │   ├── Main.java             # 程序入口
│   │   ├── DynamicBeat.java      # 主窗口 / 菜单界面
│   │   ├── Game.java             # 游戏核心逻辑（判定、计分、谱面）
│   │   ├── Note.java             # 下落音符
│   │   ├── Beat.java             # 谱面节点（时间 + 键位）
│   │   ├── Track.java            # 歌曲卡片（封装歌曲信息）
│   │   ├── Music.java            # MP3 播放（基于 JLayer）
│   │   └── KeyListener.java      # 键盘事件监听
│   ├── images/                   # 游戏图片资源
│   ├── music/                    # 音乐与音效（MP3）
│   └── jar/                      # 第三方库
│       └── jl1.0.1.jar           # JLayer（MP3 解码播放）
├── bin/                          # 编译输出目录（已忽略，不提交）
├── UML.uxf                       # UML 类图（可用 UMLet 打开）
├── 课程设计报告-基于Java的Dynamic Beat小游戏.docx   # 课程设计报告
├── .classpath / .project / .settings   # Eclipse 工程配置
└── README.md
```

## 运行环境

- **JDK 17** 及以上版本
- 无需额外安装依赖（JLayer 库已内置在 `src/jar/jl1.0.1.jar`）

## 运行方法

### 方式一：使用 Eclipse（推荐）

1. 打开 Eclipse，选择 `File → Import → General → Existing Projects into Workspace`
2. 选择本项目目录，点击 `Finish`
3. 确保项目使用 JDK 17（`右键项目 → Build Path → Configure Build Path`）
4. 展开 `src → Dynamic_beat → Main.java`，右键 `Run As → Java Application`

### 方式二：使用命令行

在 macOS / Linux 下执行：

```bash
# 1. 编译源码（输出到 bin 目录，同时加载 JLayer 库）
javac -encoding UTF-8 -cp "src/jar/jl1.0.1.jar" -d bin src/Dynamic_beat/*.java

# 2. 复制资源文件（图片和音乐）到 bin，程序通过类路径加载资源
cp -r src/images bin/
cp -r src/music bin/

# 3. 运行游戏
java -cp "bin:src/jar/jl1.0.1.jar" Dynamic_beat.Main
```

> **Windows 用户注意**：第 3 步的类路径分隔符 `:` 需改为 `;`，即：
> ```bat
> java -cp "bin;src/jar/jl1.0.1.jar" Dynamic_beat.Main
> ```

## 游戏操作

| 操作 | 说明 |
| --- | --- |
| 点击 `START` | 进入选歌界面 |
| 点击左右箭头 `←` / `→` | 切换歌曲 |
| 点击 `Easy` / `Hard` | 选择难度并开始游戏 |
| 点击左上角返回按钮 | 返回主菜单 |
| 点击右上角 `×` | 退出游戏 |

**游戏按键（7 条轨道）**：

```
S     D     F     Space     J     K     L
```

当音符下落到判定线时，按下对应键位即可；命中时机越精准，判定与得分越高。

## 判定与得分

| 判定 | 得分 |
| --- | --- |
| Perfect | +150 |
| Great | +100 |
| Good | +80 |
| Early / Late | +50 |
| Miss | 0（连击清零） |

## 技术要点

- **Java Swing** 图形界面，双缓冲绘制消除闪烁
- **多线程**：游戏主循环、音符下落、音乐播放分别由独立线程驱动
- **事件监听**：键盘（KeyAdapter）与鼠标（MouseAdapter / MouseMotionAdapter）
- **MP3 播放**：使用 JLayer（`jl1.0.1.jar`）解码播放音乐与音效
- **谱面系统**：以 `Beat[]` 数组描述「什么时间、哪个键位」出现音符

## 相关文档

- `UML.uxf`：项目 UML 类图，可用 [UMLet](https://www.umlet.com/) 打开
- `课程设计报告-基于Java的Dynamic Beat小游戏.docx`：课程设计报告（Word 文档）

## License

本项目仅用于课程设计与学习交流。
