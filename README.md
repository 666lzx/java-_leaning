## Java MySQL JDBC 示例项目

这是一个使用 **Java + MySQL + JDBC** 实现的简单商品管理示例项目，主要演示：

- **JDBC 连接 MySQL 数据库**
- **增 / 删 / 改 / 查（CRUD）操作**
- **基础面向对象设计（`Product` 商品类、`Shop` 结算示例）**

### 项目结构

- `src/jdbc_practice/Product.java`：商品实体类，包含 `id`、`name`、`price` 以及对应的 getter/setter。
- `src/jdbc_practice/Shop.java`：简单的商店结算示例，创建两个商品、放入列表，计算总价并打印。
- `src/jdbc_practice/JdbcTest.java`：JDBC 练习主类，演示：
  - 连接本地 MySQL 数据库 `shop_db`
  - 调用 `saveToDatabase` 方法向表 `product` 插入商品
  - 调用 `getAllProducts` 查询并打印所有商品
  - 调用 `updateProduct` 更新指定商品价格
  - 调用 `deleteProduct` 删除指定商品
- `lib/mysql-connector-j-8.0.33.jar`：MySQL JDBC 驱动。
- `.vscode/settings.json`：VS Code / Cursor 的 Java 项目配置（将 `src` 作为源码根目录，并自动引用 `lib` 下的 jar）。

### 环境准备

- JDK 8+（建议 8 或 11）
- 本地已安装并运行的 MySQL
- 已创建数据库：`shop_db`
- 在 `shop_db` 中创建表：

```sql
CREATE TABLE product (
  id INT PRIMARY KEY,
  name VARCHAR(100),
  price DOUBLE
);
```

- 根据你自己的数据库账号修改 `JdbcTest.java` 中的：
  - `url`（默认：`jdbc:mysql://localhost:3306/shop_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`）
  - `user`、`password`

### 在命令行编译和运行

在项目根目录 `d:\cursor code` 下：

```bash
# 编译
cd src
javac -cp "../lib/mysql-connector-j-8.0.33.jar" jdbc_practice/*.java

# 运行 Shop 示例（本地计算总价）
java -cp ".;../lib/mysql-connector-j-8.0.33.jar" jdbc_practice.Shop

# 运行 JdbcTest（连接 MySQL 并执行 CRUD）
java -cp ".;../lib/mysql-connector-j-8.0.33.jar" jdbc_practice.JdbcTest
```

> Windows 下类路径分隔符是 `;`，如果你在 macOS / Linux 下运行，请改成 `:`。

### 在 VS Code / Cursor 中运行

本项目已经配置 `.vscode/settings.json`：

- 自动识别 `src` 为源码目录
- 自动把 `lib` 下的 jar 作为依赖

你可以直接在 `JdbcTest.java` 或 `Shop.java` 文件上方点击 **“Run”/“Debug”** 按钮运行。

# java-_leaning
记录学习过程
