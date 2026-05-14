package com.example.salarymanager.controller;

import com.example.salarymanager.entity.User;
import com.example.salarymanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String index(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        // Nếu user chưa được thêm vào model (chưa có lỗi từ redirect sang), tạo mới
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }
        model.addAttribute("users", userService.searchUsers(keyword));
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        boolean isUpdate = (user.getId() != null);
        String result = userService.saveUser(user);

        if (result.equals("Success")) {
            String msg = isUpdate ? "User updated successfully" : "User created successfully";
            redirectAttributes.addFlashAttribute("successMessage", msg);
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", result);
            // Giữ lại data đang nhập dở lên form
            redirectAttributes.addFlashAttribute("user", user);
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        model.addAttribute("users", userService.getAllUsers());
        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        userService.deleteUser(id);
        redirectAttributes.addFlashAttribute("successMessage", "User removed successfully");
        return "redirect:/";
    }
}