package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AddInhousePartController {

    private final InhousePartService inhousePartService;


    public AddInhousePartController(InhousePartService inhousePartService) {
        this.inhousePartService = inhousePartService;
    }

    @GetMapping("/showInhousePartForm")
    public String showInhousePartForm(@RequestParam("partID") Long id, Model model) {
        InhousePart inhousePart = inhousePartService.findById(id);
        model.addAttribute("inhousepart", inhousePart);
        return "InhousePartForm";
    }

    @PostMapping("/saveInhousePart")
    public String saveInhousePart(InhousePart inhousePart) {
        inhousePartService.save(inhousePart);
        return "redirect:/inhouseParts";
    }
}