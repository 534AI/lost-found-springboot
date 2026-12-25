package com.campus.lostfound;

import com.campus.lostfound.entity.SysUser;
import com.campus.lostfound.mapper.SysUserMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.annotation.Resource;

@SpringBootApplication
@MapperScan("com.campus.lostfound.mapper")
public class LostFoundApplication {

    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(LostFoundApplication.class, args);
    }

    /**
     * 项目启动时自动初始化管理员账号
     * 不存在admin时自动创建，已存在则跳过
     */
    @Bean
    public CommandLineRunner initAdminUser() {
        return args -> {
            // 检查admin是否已存在
            SysUser existAdmin = sysUserMapper.selectByUsername("admin");
            if (existAdmin == null) {
                SysUser admin = new SysUser();
                admin.setUsername("admin");
                // 用项目同一个加密器加密，和登录校验完全匹配
                admin.setPassword(passwordEncoder.encode("123456"));
                admin.setRole("ROLE_ADMIN");
                sysUserMapper.insert(admin);
                System.out.println("===== 管理员账号初始化成功 =====");
                System.out.println("账号：admin  密码：123456");
            } else {
                System.out.println("===== 管理员账号已存在，跳过初始化 =====");
            }
        };
    }
}