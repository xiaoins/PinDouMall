package com.pindoumall.common.utils;

import at.favre.lib.crypto.bcrypt.BCrypt;

/**
 * 密码哈希生成工具
 * 用于生成测试数据的BCrypt密码哈希值
 * 
 * 使用说明：
 * 1. 运行main方法生成密码哈希值
 * 2. 复制输出的哈希值到SQL脚本中
 * 3. 哈希值一旦生成并提交到Git，不要再修改
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
public class PasswordHashGenerator {

    /**
     * BCrypt加密成本系数(2^12次方)
     * 必须与PasswordUtil中的保持一致
     */
    private static final int BCRYPT_COST = 12;

    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("PinDou Mall - 密码哈希生成工具");
        System.out.println("=".repeat(80));
        System.out.println();

        // 定义需要生成哈希值的密码
        String[][] testAccounts = {
            {"testuser", "test123456", "普通测试用户"},
            {"admin", "admin123456", "管理员账号"},
            {"vipuser", "vip123456", "VIP会员测试账号"},
            {"merchant", "merchant123456", "商家测试账号"}
        };

        for (String[] account : testAccounts) {
            String username = account[0];
            String password = account[1];
            String description = account[2];

            generatePasswordHash(username, password, description);
            System.out.println();
        }

        System.out.println("=".repeat(80));
        System.out.println("重要提示：");
        System.out.println("1. 每次运行生成的哈希值都不同（这是BCrypt的特性）");
        System.out.println("2. 选择一个哈希值复制到SQL脚本中");
        System.out.println("3. 一旦提交到Git，不要再修改该哈希值");
        System.out.println("4. 所有团队成员都使用相同的SQL脚本和哈希值");
        System.out.println("=".repeat(80));
    }

    /**
     * 生成单个密码的哈希值
     *
     * @param username    用户名
     * @param password    原始密码
     * @param description 描述
     */
    private static void generatePasswordHash(String username, String password, String description) {
        System.out.println("【" + description + "】");
        System.out.println("-".repeat(80));
        System.out.println("用户名: " + username);
        System.out.println("密码:   " + password);
        System.out.println();

        // 生成BCrypt哈希值
        String hash = BCrypt.withDefaults().hashToString(BCRYPT_COST, password.toCharArray());
        System.out.println("BCrypt哈希值:");
        System.out.println(hash);
        System.out.println();

        // 验证哈希值是否正确
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), hash);
        System.out.println("验证结果: " + (result.verified ? "✓ 通过" : "✗ 失败"));
        System.out.println();

        // 生成SQL插入语句示例
        System.out.println("SQL示例:");
        System.out.println("INSERT INTO `t_user` (`username`, `password`, `nickname`) VALUES");
        System.out.println("('" + username + "', '" + hash + "', '" + description + "');");
        System.out.println("-- 密码: " + password);
        System.out.println("-".repeat(80));
    }

    /**
     * 批量生成指定数量的密码哈希值（用于性能测试）
     *
     * @param password 原始密码
     * @param count    生成数量
     */
    public static void generateBatch(String password, int count) {
        System.out.println("批量生成 " + count + " 个密码哈希值...");
        System.out.println("原始密码: " + password);
        System.out.println();

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= count; i++) {
            String hash = BCrypt.withDefaults().hashToString(BCRYPT_COST, password.toCharArray());
            System.out.println(i + ". " + hash);
        }

        long endTime = System.currentTimeMillis();
        System.out.println();
        System.out.println("总耗时: " + (endTime - startTime) + "ms");
        System.out.println("平均每个: " + ((endTime - startTime) / count) + "ms");
    }

    /**
     * 验证密码和哈希值是否匹配
     *
     * @param password     原始密码
     * @param passwordHash BCrypt哈希值
     */
    public static void verify(String password, String passwordHash) {
        System.out.println("验证密码...");
        System.out.println("原始密码: " + password);
        System.out.println("哈希值:   " + passwordHash);
        System.out.println();

        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), passwordHash);

        if (result.verified) {
            System.out.println("✓ 验证通过！密码和哈希值匹配");
        } else {
            System.out.println("✗ 验证失败！密码和哈希值不匹配");
        }
    }

    /**
     * 分析BCrypt哈希值的结构
     *
     * @param passwordHash BCrypt哈希值
     */
    public static void analyzeHash(String passwordHash) {
        System.out.println("分析BCrypt哈希值...");
        System.out.println(passwordHash);
        System.out.println();

        if (passwordHash.length() != 60) {
            System.out.println("✗ 错误：BCrypt哈希值长度应该是60个字符，当前是 " + passwordHash.length());
            return;
        }

        String[] parts = passwordHash.split("\\$");
        if (parts.length != 4) {
            System.out.println("✗ 错误：BCrypt哈希值格式不正确");
            return;
        }

        System.out.println("算法版本: $" + parts[1] + "$");
        System.out.println("Cost因子: " + parts[2] + " (2^" + parts[2] + " = " + (1 << Integer.parseInt(parts[2])) + " 次迭代)");
        System.out.println("盐值+哈希: " + parts[3] + " (共 " + parts[3].length() + " 个字符)");
        System.out.println();
        System.out.println("完整格式:");
        System.out.println("$" + parts[1] + "$" + parts[2] + "$" + parts[3]);
        System.out.println(" │    │    │    └─ 盐值(22字符) + 哈希值(31字符)");
        System.out.println(" │    │    └────── Cost因子");
        System.out.println(" │    └─────────── 分隔符");
        System.out.println(" └──────────────── 算法版本");
    }
}
