package com.campus.lostfound.controller;

import com.campus.lostfound.service.Impl.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class IndexController {
    @Autowired
    private UserDetailsServiceImpl userService;

    // 首页
    @GetMapping("/index")
    public String index() {
        return "index";
    }

    // 登录页，接收错误参数
    @GetMapping("/login")
    public String loginPage(String error, Model model) {
        if (error != null) {
            model.addAttribute("msg", "用户名或密码错误");
        }
        return "login";
    }

    // 注册页面
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(String username, String password, Model model) {
        try {
            userService.register(username, password);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("msg", e.getMessage());
            return "register";
        }
    }
}