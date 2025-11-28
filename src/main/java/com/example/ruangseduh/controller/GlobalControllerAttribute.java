package com.example.ruangseduh.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;

@ControllerAdvice
public class GlobalControllerAttribute {

    @ModelAttribute
    public void addUserNameToModel(HttpSession session, Model model) {
        Object username = session.getAttribute("username");
        if (username != null) {
            model.addAttribute("username", username.toString());
        }
    }
}