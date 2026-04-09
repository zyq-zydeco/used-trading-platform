package com.example.usedtradingplatform.controller;

import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // 管理员后台首页
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        AdminService.StatData stats = adminService.getStatistics();
        model.addAttribute("stats", stats);
        return "admin/dashboard";
    }

    // 用户管理
    @GetMapping("/users")
    public String userManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        model.addAttribute("users", adminService.getAllUsers());
        return "admin/users";
    }

    // 禁用用户
    @PostMapping("/user/{id}/disable")
    public String disableUser(@PathVariable Long id) {
        adminService.disableUser(id);
        return "redirect:/admin/users";
    }

    // 启用用户
    @PostMapping("/user/{id}/enable")
    public String enableUser(@PathVariable Long id) {
        adminService.enableUser(id);
        return "redirect:/admin/users";
    }

    // 商品管理
    @GetMapping("/products")
    public String productManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        model.addAttribute("products", adminService.getAllProducts());
        return "admin/products";
    }

    // 强制下架
    @PostMapping("/product/{id}/off")
    public String forceOffShelf(@PathVariable Long id) {
        adminService.forceOffShelf(id);
        return "redirect:/admin/products";
    }
}