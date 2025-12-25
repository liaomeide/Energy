package com.cl.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OpenBrowser implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("开始自动加载指定的页面");

        // 前台首页
        try {
            Runtime.getRuntime().exec("cmd /c start http://localhost:8080/cl10057588/client/index.html");
            System.out.println("\n=== 前台首页 ===");
            System.out.println("地址: http://localhost:8080/cl10057588/client/index.html");
            System.out.println("用户名: 用户账号1 | 密码: 123456\n");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // 后台首页
        try {
            Runtime.getRuntime().exec("cmd /c start http://localhost:8080/cl10057588/manage/index.html");
            System.out.println("\n=== 后台首页 ===");
            System.out.println("地址: http://localhost:8080/cl10057588/manage/index.html");
            System.out.println("用户名: admin | 密码: admin\n");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
