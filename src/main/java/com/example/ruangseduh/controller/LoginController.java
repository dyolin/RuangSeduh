package com.example.ruangseduh.controller;

import com.example.ruangseduh.model.user.User;
import com.example.ruangseduh.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class LoginController {

    @Autowired
    private AuthService authService;

    @GetMapping("/adminDashboard")
    public String showAdminDashboard(HttpSession session, Model model) {
        if(!checkLogin(session)) {
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }
        System.out.println("Opening admin dashboard");
        return "admin-dashboard";
    }

    @GetMapping("/userDashboard")
    public String showUserDashboard() {
        System.out.println("Opening user dashboard");
        return "index";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        System.out.println("Redirecting to loginPage.html");
        return "user/LoginPage";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = authService.login(username, password);
        if(user != null) {
            System.out.println("Logged in user: " + user.getUsername());
            System.out.println("Username: " + user.getUsername());
            System.out.println("Password: " + user.getPassword());
            System.out.println("Role: " + user.getRole());

            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRole());
            if(user.getRole().equals("admin")) {
                System.out.println("Redirecting to admin page");
                return "redirect:/adminDashboard";
            }else {
                System.out.println("Redirecting to client page");
                model.addAttribute("username", user.getUsername());
                return "redirect:/userDashboard";
            }

        }else{
            System.out.println(user);
            model.addAttribute("error", "Invalid email or password");
            return "user/LoginPage";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        System.out.println("Logged out");
        return "redirect:/login?logout=true";
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        System.out.println("Redirecting to register.html");
        return "user/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        if (authService.isUserRegistered(user.getUsername())) {
            model.addAttribute("error", "Username already taken.");
            return "user/register";
        }

        user.setRole("user");
        authService.registerUser(user);
        return "redirect:/login";
    }

    @GetMapping("/user/showAllUsers")
    public String showAllUsers(HttpSession session, Model model) {
        if(!checkLogin(session)){
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }

        System.out.println("Getting all users");
        List<User> users = authService.getAllUsers();
        model.addAttribute("users", users);
        System.out.println("Redirecting to showUser.html");
        return "user/showUser"; // Matches your template name
    }

    @PostMapping("/user/delete")
    public String deleteUser(@RequestParam("id") int id, HttpSession session, Model model) {
        if(!checkLogin(session)){
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }

        System.out.println("Deleting user: " + id);
        authService.deleteUserById(id);
        System.out.println("User deleted");
        System.out.println("Redirecting to showUser.html");
        return "redirect:/user/showAllUsers";
    }

    @GetMapping("/user/edit/{id}")
    public String showEditUserForm(@PathVariable("id") int id, Model model, HttpSession session) {
        if(!checkLogin(session)){
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }
        User user = authService.getUserById(id);
        model.addAttribute("user", user);
        System.out.println("Opening edit user page");
        return "user/editUser";
    }

    @PostMapping("/user/update")
    public String updateUser(@ModelAttribute User user, HttpSession session, Model model) {
        if(!checkLogin(session)){
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }

        User existUser = authService.getUserById(user.getId());

        // Keep existing password if left blank
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            user.setPassword(existUser.getPassword());
        }
        System.out.println("Updating user: " + user.getUsername());
        authService.updateUser(user);
        System.out.println("User updated");
        System.out.println("Redirecting to showUser.html");
        return "redirect:/user/showAllUsers";
    }

    private boolean checkLogin(HttpSession session) {
        Object role = session.getAttribute("role");
        System.out.println("from check login: " + role);
        return "admin".equals(role);
    }
}
