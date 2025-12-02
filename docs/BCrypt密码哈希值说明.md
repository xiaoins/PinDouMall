# BCrypt密码哈希值说明

## 📌 核心问题

您提到的关键问题：**"哈希值在他人拉取项目时总是重新创建、修改"**

## ✅ 解决方案总结

### 问题本质

BCrypt算法的特点是：**每次加密同一个密码，会产生不同的哈希值**

```java
String password = "test123456";

String hash1 = BCrypt.encode(password);
// $2a$12$ABC123...

String hash2 = BCrypt.encode(password);
// $2a$12$XYZ789... （完全不同！）
```

### 为什么会这样？

BCrypt每次加密时会生成**随机盐值(salt)**，导致哈希值不同。这是为了安全性设计的特性。

### 如何确保团队统一？

**✅ 正确做法**：在SQL初始化脚本中使用**固定的预生成哈希值**

```sql
-- ✅ 正确：使用固定的哈希值
INSERT INTO t_user (username, password) VALUES
('testuser', '$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K');
-- 密码：test123456
```

**❌ 错误做法**：在SQL中动态生成哈希值

```sql
-- ❌ 错误：每次执行都会生成不同的哈希值
INSERT INTO t_user (username, password) VALUES
('testuser', BCrypt.hash('test123456'));  -- 不要这样做！
```

---

## 🎯 项目中的实现

### 1. SQL脚本（已固定）

文件位置：`scripts/sql/init-user.sql`

```sql
-- 测试用户（密码：test123456）
INSERT INTO `t_user` (`username`, `password`, `mobile`) VALUES
('testuser', '$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K', '13800138000');
```

**重点**：
- ✅ 哈希值是固定的：`$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K`
- ✅ 所有人从GitHub拉取后，这个哈希值都一样
- ✅ 所有人都能用 `test123456` 登录

### 2. 工作流程

```
开发者A                          开发者B
   │                                │
   ├─ git clone                    ├─ git clone
   ├─ docker-compose up            ├─ docker-compose up
   ├─ MySQL自动执行init-user.sql   ├─ MySQL自动执行init-user.sql
   ├─ 密码哈希值：$2a$12$6ZO...    ├─ 密码哈希值：$2a$12$6ZO...（相同！）
   ├─ 登录：testuser/test123456    ├─ 登录：testuser/test123456
   └─ ✓ 成功                       └─ ✓ 成功
```

### 3. 验证一致性

**开发者A**的数据库：
```sql
SELECT password FROM t_user WHERE username = 'testuser';
-- $2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K
```

**开发者B**的数据库：
```sql
SELECT password FROM t_user WHERE username = 'testuser';
-- $2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K
```

**结果**：完全相同！✅

---

## 🛠️ 如何生成新的测试账号

### 方式一：运行工具类（推荐）

```bash
cd pindoumall-common
mvn exec:java -Dexec.mainClass="com.pindoumall.common.utils.PasswordHashGenerator"
```

**输出示例**：
```
【普通测试用户】
用户名: testuser
密码:   test123456
BCrypt哈希值:
$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K
验证结果: ✓ 通过

SQL示例:
INSERT INTO `t_user` (`username`, `password`, `nickname`) VALUES
('testuser', '$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K', '普通测试用户');
-- 密码: test123456
```

### 方式二：编写测试方法

```java
@Test
void generatePasswordHash() {
    String password = "newpassword123";
    String hash = PasswordUtil.encode(password);
    
    System.out.println("原密码: " + password);
    System.out.println("哈希值: " + hash);
    
    // 复制哈希值到SQL脚本
}
```

### 方式三：使用在线工具

访问：https://bcrypt-generator.com/

- 输入密码：`test123456`
- Rounds：`12`
- 生成哈希值
- **重要**：必须在本地验证是否正确！

---

## ⚠️ 关键注意事项

### 1. 不要修改已提交的哈希值

```sql
-- ✅ 初次提交时确定好
INSERT INTO t_user (username, password) VALUES
('testuser', '$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K');

-- ❌ 不要在后续PR中修改这个哈希值
-- 否则其他开发者的测试账号密码会失效！
```

### 2. 文档和SQL保持一致

| 文档 | SQL脚本 | 状态 |
|-----|---------|------|
| 密码：test123456 | 哈希值：$2a$12$6ZO... | ✅ 一致 |
| 密码：test123456 | 哈希值：$2a$12$ABC... | ❌ 不一致（错误）|

### 3. 添加新账号的流程

1. **生成哈希值**（使用工具类）
2. **验证哈希值**（确保能用密码登录）
3. **添加到SQL脚本**
4. **更新文档**（测试账号说明.md）
5. **提交PR**
6. **通知团队**（新的测试账号）

### 4. Git提交注意

```bash
# 检查SQL脚本的修改
git diff scripts/sql/init-user.sql

# 确保只是新增，没有修改已有的哈希值
# ✅ 正确：+INSERT INTO t_user ...
# ❌ 错误：-'$2a$12$OLD...'  +'$2a$12$NEW...'
```

---

## 📊 BCrypt哈希值结构

```
$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K
│ │  │ │                     │                                  │
│ │  │ └─ 盐值(22字符)────────┘                                  │
│ │  │                                                          │
│ │  └─ Cost因子(12 = 2^12 = 4096次迭代) ─────────────────────────┘
│ │                                                          
│ └─ 算法版本(2a = BCrypt)                                    
│                                                             
└─ 固定前缀                                                   

总长度: 60个字符
```

### 为什么盐值不同，但验证能通过？

BCrypt验证流程：
1. 从数据库读取完整哈希值（包含盐值）
2. 提取盐值部分
3. 使用相同的盐值对用户输入的密码加密
4. 比对两次加密结果

**关键**：盐值已经包含在哈希值中，所以验证时能正确提取并使用！

---

## 🧪 验证测试

### 测试1：验证固定哈希值

```java
@Test
void testFixedHash() {
    String password = "test123456";
    String dbHash = "$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K";
    
    boolean matches = PasswordUtil.matches(password, dbHash);
    assertTrue(matches, "固定哈希值验证应该通过");
}
```

### 测试2：验证不同团队成员

```java
@SpringBootTest
class TeamConsistencyTest {
    
    @Autowired
    private UserService userService;
    
    @Test
    void testAllTeamMembersCanLogin() {
        // 模拟不同团队成员使用相同的测试账号
        for (int i = 1; i <= 10; i++) {
            UserLoginDTO loginDTO = new UserLoginDTO();
            loginDTO.setUsername("testuser");
            loginDTO.setPassword("test123456");
            
            UserLoginVO result = userService.login(loginDTO);
            assertNotNull(result);
            assertEquals("testuser", result.getUsername());
            
            System.out.println("团队成员 " + i + " 登录成功");
        }
    }
}
```

---

## 📚 相关文档

- [测试账号说明](测试账号说明.md)
- [常见问题-密码验证错误](常见问题-密码验证错误.md)
- [数据库快速启动指南](数据库快速启动指南.md)
- [PasswordUtil工具类](../pindoumall-common/src/main/java/com/pindoumall/common/utils/PasswordUtil.java)
- [PasswordHashGenerator工具类](../pindoumall-common/src/main/java/com/pindoumall/common/utils/PasswordHashGenerator.java)

---

**总结**：通过在SQL脚本中使用**固定的BCrypt哈希值**，确保所有从GitHub拉取项目的开发者都能使用相同的测试账号，不会出现"哈希值总是重新创建"的问题！

**最后更新**: 2025-01-01
