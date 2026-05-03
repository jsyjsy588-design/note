# Git Flow Level 1 学习记录

这个文档用当前的备忘录 APK 项目做例子，说明 Git 的基本流程、常用命令是什么意思，以及本次实际提交是怎么做的。

## 1. Git 是用来做什么的

Git 可以理解成项目的“存档系统”。

你每完成一个小功能，就可以用 Git 存一次档。以后如果项目坏了、想对比修改、想知道某个功能是什么时候加的，都可以通过这些存档找到答案。

这就是为什么要用 Git：

- 规范：每次改动都有说明。
- 可追溯：能知道谁在什么时候改了什么。
- 可回退：如果代码写坏了，可以回到之前的状态。
- 方便协作：以后上传到 GitHub，别人也能看懂项目历史。
- 保持 clean：不要把所有乱七八糟的临时文件都混进项目。

## 2. 开发前先想清楚三件事

### 2.1 目标是什么

本项目的目标：

做一个 Android 备忘录 APK，可以新增备忘录，并把数据保存在手机本地。

最终产物：

一个可以运行的 APK。

用途：

练习 Android Studio、Compose、本地存储和 Git 基本工作流。

### 2.2 为了实现目标，要拆成哪些小目标

可以拆成：

1. 创建 Android 项目。
2. 写备忘录数据结构。
3. 写备忘录列表页面。
4. 写新增备忘录弹窗。
5. 把备忘录保存到本地。
6. 支持删除备忘录。
7. 修复 Gradle / Kotlin 编译问题。
8. 用 Git 提交当前成果。

### 2.3 每完成一个小目标，就提交一次

推荐节奏：

写一点，测试一下，确认能跑，再提交一次。

不要等整个项目全部写完才提交。一次提交越大，越难看懂，也越难回退。

## 3. Git 常用命令解释

### git init

意思：把当前文件夹变成一个 Git 仓库。

什么时候用：

新建项目时用一次就够了。

例子：

```bash
git init
```

当前项目已经是 Git 仓库，所以本次没有再执行 `git init`。

### git clone

意思：从远程地址下载一个已有仓库。

什么时候用：

别人已经有项目了，你要把它下载到自己电脑上。

例子：

```bash
git clone https://github.com/example/example.git
```

本项目是本地已有项目，所以本次没有执行 `git clone`。

### git config

意思：配置 Git 用户信息。

重点配置：

```bash
git config user.name "Your Name"
git config user.email "you@example.com"
```

这表示“这次提交是谁做的”。

当前项目已经配置好了，所以本次没有修改配置。

### git status

意思：查看当前仓库状态。

它会告诉你：

- 哪些文件被修改了。
- 哪些文件是新建的。
- 哪些文件已经准备提交。
- 有没有东西还没提交。

例子：

```bash
git status
```

### git add

意思：把文件加入“暂存区”。

可以理解成：

我决定把这些文件放进下一次提交。

例子：

```bash
git add app/src/main/java/com/example/note
```

注意：

`git add` 只是准备提交，还没有真正存档。

### git commit

意思：真正创建一次提交记录。

例子：

```bash
git commit -m "feat: implement local note app"
```

提交后，Git 会保存这次代码快照。

### git diff

意思：查看文件具体改了什么。

例子：

```bash
git diff
```

如果已经 `git add` 了，想看暂存区里的改动：

```bash
git diff --cached
```

### git log

意思：查看提交历史。

例子：

```bash
git log --oneline
```

`--oneline` 会让历史显示得更简洁。

## 4. Commit Message 规范

推荐格式：

```text
type(scope): message
```

也可以先用简单版：

```text
type: message
```

常见 type：

- `init`：初始化项目。
- `feat`：新增功能。
- `fix`：修复 bug。
- `chore`：杂项修改，比如配置、忽略文件、整理项目。
- `perf`：性能优化。

例子：

```bash
git commit -m "init: create android note project"
git commit -m "feat: add note list screen"
git commit -m "feat: persist notes locally"
git commit -m "fix: resolve gradle build error"
git commit -m "chore: update gitignore"
```

## 5. 当前备忘录 APK 的真实操作记录

### 5.1 当前项目位置

```text
C:\Users\jsy\AndroidStudioProjects\note
```

### 5.2 检查当前仓库

执行：

```bash
git status --short
```

含义：

查看有哪些文件被修改，哪些文件是新建的。

当时看到：

```text
 M app/build.gradle.kts
 M app/src/main/java/com/example/note/MainActivity.kt
 M build.gradle.kts
 M gradle.properties
 M gradle/libs.versions.toml
?? .idea/
?? app/src/main/java/com/example/note/data/
?? app/src/main/java/com/example/note/repositories/
?? app/src/main/java/com/example/note/ui/NoteScreen.kt
?? app/src/main/java/com/example/note/viewmodels/
```

解释：

- `M` 表示 tracked 文件被修改了。
- `??` 表示 untracked 新文件，Git 还没开始管理。
- `.idea/` 是 Android Studio 的本地配置目录，一般不提交。
- `app/src/main/java/com/example/note/...` 是项目源码，应该提交。

### 5.3 检查 Git 用户配置

执行：

```bash
git config user.name
git config user.email
```

结果：

当前仓库已经配置了用户名和邮箱，所以不需要重新配置。

### 5.4 忽略 Android Studio 本地配置目录

修改 `.gitignore`，加入：

```text
/.idea/
```

原因：

`.idea/` 主要是本机 Android Studio 的个人配置，不属于 APK 功能代码。提交它容易造成项目变乱，也容易和别人的 IDE 配置冲突。

### 5.5 准备提交文件

本次应该提交：

```bash
git add .gitignore
git add app/build.gradle.kts
git add build.gradle.kts
git add gradle.properties
git add gradle/libs.versions.toml
git add app/src/main/java/com/example/note
git add docs/git-flow-level1.md
```

含义：

把本次要保存的文件加入暂存区。

### 5.6 创建提交

本次提交信息建议：

```bash
git commit -m "feat: implement local note app"
```

含义：

保存一次项目快照。这个提交表示：实现了本地备忘录 APK 的主要功能。

### 5.7 本次实际执行结果

本次已经实际执行的提交是：

```text
4f0eb3f feat: implement local note app and git guide
```

执行完后，工作区已经变干净了，也就是 `git status` 没有新的未提交改动。

## 6. 本次 APK 实现了什么

本次项目实现内容：

- 显示备忘录列表。
- 点击 `+` 添加备忘录。
- 输入标题和内容。
- 保存到本地。
- 重启应用后仍能读取本地数据。
- 删除已有备忘录。
- 修复中文乱码。
- 修复 Gradle / Kotlin / Room 相关构建问题。

本地存储方式：

使用 `SharedPreferences + JSON` 保存备忘录列表。

选择这个方案的原因：

这个项目目前是 Level1 简单备忘录，数据结构简单，用 SharedPreferences 更轻量，也避免 Room、KSP、kapt 在当前 Gradle 版本下的兼容问题。

## 7. 以后继续开发时怎么做

每次开发都按这个顺序：

```bash
git status
```

看当前状态。

```bash
git add 你改过并且想提交的文件
```

选择要提交的文件。

```bash
git commit -m "type: message"
```

提交一次清晰的记录。

然后继续写下一个小功能。

## 8. 一个适合本项目的后续提交例子

如果以后加“编辑备忘录”功能，可以这样：

```bash
git status
git add app/src/main/java/com/example/note
git commit -m "feat: support editing notes"
```

如果以后只是改界面文字：

```bash
git status
git add app/src/main/java/com/example/note/ui/NoteScreen.kt
git commit -m "chore: polish note screen text"
```

如果以后修复保存 bug：

```bash
git status
git add app/src/main/java/com/example/note/repositories/NoteRepository.kt
git commit -m "fix: persist notes after app restart"
```

## 9. 最重要的一句话

Git 的核心不是背命令，而是养成习惯：

每完成一个明确的小目标，就提交一次清楚的记录。
