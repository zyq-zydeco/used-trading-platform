package com.example.usedtradingplatform.controller;

import com.example.usedtradingplatform.dto.LoginDTO;
import com.example.usedtradingplatform.dto.RegisterDTO;
import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.digest.DigestUtils;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 登录页面
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // 登录处理
    @PostMapping("/login")
    public String login(LoginDTO loginDTO, HttpSession session, Model model) {
        System.out.println("========================================");
        System.out.println("【登录请求】");
        System.out.println("用户名: " + loginDTO.getUsername());
        System.out.println("密码: " + loginDTO.getPassword());
        System.out.println("========================================");

        User user = userService.login(loginDTO.getUsername(), loginDTO.getPassword());

        if (user != null) {
            System.out.println("【登录成功】用户: " + user.getUsername());
            session.setAttribute("user", user);
            if ("admin".equals(user.getRole())) {
                return "redirect:/admin/dashboard";
            }
            return "redirect:/";
        }
        System.out.println("【登录失败】用户名或密码错误");
        model.addAttribute("error", "用户名或密码错误");
        return "login";
    }

    // 注册页面
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // 注册处理
    @PostMapping("/register")
    public String register(RegisterDTO registerDTO, Model model) {
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            model.addAttribute("error", "两次输入的密码不一致");
            return "register";
        }

        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(registerDTO.getPassword());
        user.setPhone(registerDTO.getPhone());
        user.setAddress(registerDTO.getAddress());

        if (userService.register(user)) {
            return "redirect:/login";
        }
        model.addAttribute("error", "注册失败，用户名或手机号已存在");
        return "register";
    }

    // 个人中心
    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", userService.getUserById(user.getId()));
        return "profile";
    }

    // 更新个人信息
    @PostMapping("/profile/update")
    public String updateProfile(User updatedUser, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            updatedUser.setId(user.getId());
            updatedUser.setPassword(user.getPassword()); // 保持原密码
            updatedUser.setUsername(user.getUsername()); // 保持原用户名
            if (userService.updateUser(updatedUser)) {
                session.setAttribute("user", userService.getUserById(user.getId()));
            }
        }
        return "redirect:/profile";
    }

    // 修改密码
    @PostMapping("/profile/change-password")
    public String changePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 HttpSession session,
                                 Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        // 验证原密码
        User dbUser = userService.getUserById(user.getId());
        String encryptedOld = DigestUtils.md5Hex((oldPassword + "trading_salt").getBytes(StandardCharsets.UTF_8));
        if (!dbUser.getPassword().equals(encryptedOld)) {
            model.addAttribute("error", "原密码错误");
            return "profile";
        }

        // 验证新密码
        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "两次输入的新密码不一致");
            return "profile";
        }

        // 更新密码
        String encryptedNew = DigestUtils.md5Hex((newPassword + "trading_salt").getBytes(StandardCharsets.UTF_8));
        dbUser.setPassword(encryptedNew);
        userService.updateUser(dbUser);

        model.addAttribute("success", "密码修改成功，请重新登录");
        session.invalidate();
        return "redirect:/login";
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}