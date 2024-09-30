package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class PurchaseResultController {

    @GetMapping("/purchaseResult")
    public String checkout(Model model) {
        model.addAttribute("message", "Thank you for your purchase!");
        return "checkout";
    }
}
