---
name: "spring-boot-generator"
description: "使用SpringBoot生成技能，创建一个Web项目，端口8080，包名com.example.demo，依赖包含Spring Web、MySQL Driver、MyBatis-Plus、Lombok、DevTools"
---

# Spring Boot 项目生成器

## 功能

这个技能用于快速生成一个基于 Spring Boot 的 Web 项目，包含以下特性：

- **项目配置**：
  - 端口：8080
  - 包名：com.example.demo
  
- **依赖项**：
  - Spring Web - 用于构建 Web 应用程序
  - MySQL Driver - MySQL 数据库驱动
  - MyBatis-Plus - 增强的 MyBatis 持久层框架
  - Lombok - 简化 Java 代码的工具
  - DevTools - 开发工具，支持热部署

## 使用方法

当用户需要创建一个 Spring Boot 项目时，调用此技能。

## 项目结构

生成的项目将包含：
- 标准的 Maven/Gradle 项目结构
- 主应用程序入口类
- application.yml 配置文件
- 示例 Controller
- 必要的依赖配置

## 注意事项

1. 确保用户已安装 Java 开发环境（JDK 8+）
2. 确保用户已配置 Maven 或 Gradle
3. 项目创建后需要配置数据库连接信息
