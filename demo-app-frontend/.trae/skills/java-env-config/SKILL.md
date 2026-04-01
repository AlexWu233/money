---
name: "java-env-config"
description: "配置Java开发环境，使用JDK 17和指定Maven路径。Invoke when user needs to configure Java environment with specific JDK version and Maven path."
---

# Java 开发环境配置

## 环境信息

- **JDK 版本**: JDK 17
- **Maven 路径**: `/Users/alexwu/Downloads/apache-maven-3.6.3/bin/mvn`

## 配置步骤

### 1. 检查 JDK 17 安装

```bash
java -version
javac -version
```

确保输出显示 Java 17 版本信息。

### 2. 配置 Maven 环境

在 `~/.zshrc` 或 `~/.bash_profile` 中添加：

```bash
# Maven 配置
export MAVEN_HOME=/Users/alexwu/Downloads/apache-maven-3.6.3
export PATH=$MAVEN_HOME/bin:$PATH
```

然后执行：
```bash
source ~/.zshrc  # 或 source ~/.bash_profile
```

### 3. 验证 Maven 配置

```bash
mvn -v
```

应该显示 Maven 版本和使用的 JDK 版本。

### 4. 项目 pom.xml 配置

确保项目的 `pom.xml` 包含以下配置：

```xml
<properties>
    <java.version>17</java.version>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

## 使用说明

1. 创建新项目时，确保使用 JDK 17 作为项目 SDK
2. 构建项目时使用配置的 Maven 路径
3. 在 IDE 中设置项目的 Java 语言级别为 17

## 常见问题

### Maven 命令找不到
- 检查 `MAVEN_HOME` 路径是否正确
- 确保 Maven 的 `bin` 目录在 PATH 中
- 重新加载 shell 配置文件

### JDK 版本不匹配
- 检查 `JAVA_HOME` 环境变量
- 确保 `java -version` 显示 JDK 17
- 在 IDE 中检查项目 SDK 设置
