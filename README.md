# JAR 反编译

把 `.jar` 里的 `.class` 还原成可读的 Java 源码。按本机环境写（Windows + 已安装的 JDK），命令可直接复制。

更早一版说明仍保留在 [如何反编译JAR.md](./如何反编译JAR.md)，以本文为准。

**本机已就绪**

| 工具 | 路径 |
|------|------|
| JDK 17（跑 CFR / javap） | `D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe` |
| JDK 8（给 JD-GUI 用） | `D:\Program Files\Java\jdk8\jdk-1.8.411` |
| CFR | `C:\Users\74134\Desktop\1\tools\cfr-0.152.jar` |
| JD-GUI | `C:\Users\74134\Desktop\1\jd-gui-windows-1.6.6\jd-gui-windows-1.6.6\jd-gui.exe` |

工作目录建议：`C:\Users\74134\Desktop\1`

---

## 0. 怎么选

| 方式 | 适合 | 输出 | 中文注解 | 推荐度 |
|------|------|------|----------|--------|
| **CFR 命令行** | 批量导出源码、脚本化 | 整个目录的 `.java` | 加参数后正常 | **首选** |
| **JD-GUI** | 随手点开看某个类 | 界面浏览，可另存源码 | 一般正常 | 看代码方便 |
| **IntelliJ IDEA** | 已经在用 IDEA | 点开 `.class` 即看 | 正常 | 开发时随手看 |
| **javap** | 核对字节码、方法签名 | 不是 Java 源码 | — | 辅助 |
| Vineflower / Procyon / Recaf | CFR 效果差、或要改字节码时 | 视工具而定 | 视工具而定 | 备选 |

日常：**导出源码用 CFR，随手浏览用 JD-GUI 或 IDEA。**

只能用于你有权分析的代码（自己的项目、已授权依赖、安全审计等）。

---

## 1. CFR（命令行，推荐）

CFR 把整个 JAR 反编译成 `.java` 文件树。需要 Java 8 及以上；用 JDK 17 跑即可，和 JAR 当初用几编译无关。

### 1.1 通用一行命令

在 PowerShell 中把 `你的包.jar` 和输出目录改掉：

```powershell
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe" -Dfile.encoding=UTF-8 -jar "C:\Users\74134\Desktop\1\tools\cfr-0.152.jar" "你的包.jar" --outputdir decompiled --hideutf false
```

两个参数不要去掉：

- `-Dfile.encoding=UTF-8`：源文件按 UTF-8 写出（Cursor / IDEA 才能正确显示中文）
- `--hideutf false`：不要把中文写成 `\u7ec4\u540d\u5b57`，直接输出「组名字」

成功后用 IDEA 或 Cursor 打开输出目录即可。

### 1.2 本目录两个 JAR 的现成命令

**ab-bpm-service-client-5.13.0.jar** → `decompiled-ab-bpm-service-client`

```powershell
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe" -Dfile.encoding=UTF-8 -jar "C:\Users\74134\Desktop\1\tools\cfr-0.152.jar" "C:\Users\74134\Desktop\1\ab-bpm-service-client-5.13.0.jar" --outputdir "C:\Users\74134\Desktop\1\decompiled-ab-bpm-service-client" --hideutf false
```

**gheron-bpm-org-api-2.0.0.jar** → `decompiled-gheron-bpm-org-api`

```powershell
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe" -Dfile.encoding=UTF-8 -jar "C:\Users\74134\Desktop\1\tools\cfr-0.152.jar" "C:\Users\74134\Desktop\1\gheron-bpm-org-api-2.0.0.jar" --outputdir "C:\Users\74134\Desktop\1\decompiled-gheron-bpm-org-api" --hideutf false
```

### 1.3 常用参数

```powershell
$java = "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe"
$cfr  = "C:\Users\74134\Desktop\1\tools\cfr-0.152.jar"
$jar  = "你的包.jar"
$out  = "decompiled-你的包"

# 标准导出（中文 + UTF-8）
& $java -Dfile.encoding=UTF-8 -jar $cfr $jar --outputdir $out --hideutf false

# 少打日志
& $java -Dfile.encoding=UTF-8 -jar $cfr $jar --outputdir $out --hideutf false --silent true

# 只反编译某一个类
& $java -Dfile.encoding=UTF-8 -jar $cfr $jar --outputdir $out --hideutf false com.xxx.Foo

# 查看全部参数
& $java -jar $cfr --help
```

### 1.4 CFR 丢失时

从 https://github.com/leibnitz27/cfr/releases 下载 `cfr-0.152.jar`，放到 `C:\Users\74134\Desktop\1\tools\`。

---

## 2. JD-GUI（图形界面）

适合打开 JAR 后点着看，不必先导出全部源码。

### 2.1 启动

双击：

`C:\Users\74134\Desktop\1\jd-gui-windows-1.6.6\jd-gui-windows-1.6.6\jd-gui.exe`

本机用户环境变量已配置：

- `JAVA_HOME` = `D:\Program Files\Java\jdk8\jdk-1.8.411`
- `Path` 最前面是该 JDK 的 `bin` 和 `jre\bin`

JD-GUI 的 Windows 包装器要求 **JRE 1.8**。若仍弹出 `This application requires a Java Runtime Environment 1.8.0`：

1. 关掉资源管理器窗口再双击（新进程才读得到环境变量）
2. 或把 `启动JD-GUI.bat` 放到 `jd-gui.exe` 同一目录后双击 bat

也可在 PowerShell 里：

```powershell
$env:JAVA_HOME = "D:\Program Files\Java\jdk8\jdk-1.8.411\jre"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
Start-Process "C:\Users\74134\Desktop\1\jd-gui-windows-1.6.6\jd-gui-windows-1.6.6\jd-gui.exe"
```

### 2.2 使用

1. **File → Open File**，选 `.jar`（或把 jar 拖进窗口）
2. 左侧按包名展开，点类名看源码
3. 导出全部源码：**File → Save All Sources**，保存为 zip，再解压
4. 搜索：**Navigation → Open Type**（或快捷键 `Ctrl+Shift+T`）

JD-GUI 1.6.6 对较新的 Java 语法（14+）支持一般，导出大批量源码时仍建议用 CFR。

---

## 3. IntelliJ IDEA（内置 FernFlower）

适合已经把 JAR 当依赖引进项目时，点一下就看。

1. 打开任意 Java 项目（或新建空项目）
2. **File → Project Structure → Libraries → + → Java**，选中目标 `.jar`
3. 在 Project 视图展开该 Library，点 `.class`，右侧就是反编译结果
4. 若要保存成文件：在反编译窗口点 **Download Sources** 往往没有源；请改用 CFR 导出
5. 可安装插件 **Java Bytecode Decompiler**，或 Settings 里把默认反编译器换成 FernFlower

IDEA 不会自动在磁盘上生成一份完整 `decompiled/` 目录，要整包源码请用第 1 节的 CFR。

---

## 4. javap（看字节码，不是 Java 源码）

用来核对方法签名、常量池、反汇编，不能当源码阅读。

```powershell
$javaHome = "D:\Program Files\Java\jdk17\jdk-17.0.17"

# 列出 JAR 里的条目
& "$javaHome\bin\jar.exe" tf "C:\Users\74134\Desktop\1\gheron-bpm-org-api-2.0.0.jar"

# 看某个类的方法签名
& "$javaHome\bin\javap.exe" -classpath "C:\Users\74134\Desktop\1\gheron-bpm-org-api-2.0.0.jar" com.ghidri.gheron.bpmorg.dto.IBpmGroup

# 反汇编（更细）
& "$javaHome\bin\javap.exe" -c -p -classpath "C:\Users\74134\Desktop\1\gheron-bpm-org-api-2.0.0.jar" com.ghidri.gheron.bpmorg.dto.IBpmGroup
```

---

## 5. 其它反编译器（备选）

CFR 结果难看、语法新、或要编辑字节码时再用。都需要本机 `java`。

### 5.1 Vineflower（原 FernFlower 延续）

对较新 Java（record、switch 表达式等）往往比 JD-GUI 好。

```powershell
# 自行下载 vineflower.jar 后：
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe" -jar vineflower.jar "你的包.jar" decompiled-vf
```

### 5.2 Procyon

对泛型、枚举有时更干净。

```powershell
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe" -jar procyon-decompiler.jar -o decompiled-procyon "你的包.jar"
```

### 5.3 Recaf

图形工具，能看反编译结果，也能改字节码再导出 JAR。适合「看 + 小改」，不适合当日常导出器。官网：https://www.coley.software/Recaf/

### 5.4 在线网站

把 JAR 上传到网页反编译。体积大、代码敏感时不要用。本机已有 CFR / JD-GUI，不必走在线。

---

## 6. 反编译之前：先看 JAR 里有什么（可选）

JAR 本质是 ZIP。只想确认有没有 `.class` 时：

```powershell
& "D:\Program Files\Java\jdk17\jdk-17.0.17\bin\jar.exe" tf "你的包.jar"
```

或：

```powershell
Copy-Item "你的包.jar" "你的包.zip"
Expand-Archive "你的包.zip" -DestinationPath "jar-extracted" -Force
```

解压出来的是 `.class`，**不是源码**，看完可以整目录删掉。真正要读的是 CFR / JD-GUI 导出的 `.java`。

看到 `META-INF/maven/.../pom.xml` 说明这是 Maven 构件，可对照 groupId / artifactId 找官方源码，有时比反编译更准。

---

## 7. 本机 JDK 路径

PATH 里不一定有 `java`，命令里请写绝对路径。

| 版本 | `java.exe` | 用途 |
|------|------------|------|
| JDK 17 | `D:\Program Files\Java\jdk17\jdk-17.0.17\bin\java.exe` | CFR、javap、jar |
| JDK 21 | `D:\Program Files\Java\jdk21\jdk-21.0.9\bin\java.exe` | 更高版本 class 文件 |
| JDK 8 | `D:\Program Files\Java\jdk8\jdk-1.8.411\bin\java.exe` | JD-GUI 启动 |

若 CFR 报 `Unsupported class file major version`，改用 JDK 21 再跑同一条 CFR 命令。

---

## 8. 注意与限制

- 反编译还原的是字节码逻辑：**原注释、部分局部变量名、部分泛型**可能丢失。
- ProGuard / R8 **混淆**后类名会变成 `a`、`b`，需要 `mapping.txt` / `proguard.map` 才能对回原名。
- **一次只处理一个 JAR**。依赖不会自动展开，其它 JAR 再跑一遍命令。
- 不要用 Cursor 直接打开 `.class` 当源码读，请打开 `decompiled-*` 里的 `.java`。
- 不要用解压目录（如曾经的 `jar-extracted`）当源码；那种目录可删。

---

## 9. 失败排查

| 现象 | 处理 |
|------|------|
| `无法将 java 项识别为 cmdlet` | 不要直接打 `java`，用上面的绝对路径 |
| JD-GUI 提示需要 JRE 1.8.0 | 确认 `JAVA_HOME` 指向 JDK 8；新开资源管理器再双击；或用 bat 启动 |
| 注解是 `\u7ec4\u540d\u5b57` | 命令加上 `--hideutf false` |
| 中文变成乱码 | 加上 `-Dfile.encoding=UTF-8`，用 UTF-8 打开 `.java` |
| 输出目录是空的 | JAR 里可能没有 `.class`（纯资源包） |
| 类很少 / 全是 `a.class` | 已被混淆，需要 mapping |
| `Unsupported class file major version` | 换 JDK 21 跑 CFR |
| IDEA 点开 class 是乱码或空白 | 把 jar 加到 Libraries，或改用 CFR 导出 |

---

## 10. 建议工作流

1. 用 `jar tf` 确认里面有 `.class`。
2. **CFR 导出**到 `decompiled-包名`（中文参数带上）。
3. 用 Cursor / IDEA 打开该目录读 `.java`。
4. 只想快速翻某一个类时，用 **JD-GUI** 打开同一个 JAR。
5. 需要核对方法是不是编译器生成的，再用 **javap -c**。
