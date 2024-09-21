package com.example.demo.controllers.controller;

import com.example.demo.service.PartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DeletePartController {

    private final PartService partService;

    @Autowired
    public DeletePartController(PartService partService) {
        this.partService = partService;
    }

    @GetMapping("/deletepage")
    public String showDeletePage(Model model) {
        return "deletepage";
    }

    @PostMapping("/delete")
    public String deletePart(@RequestParam("partId") Long partId) {
        partService.deleteById(partId);
        return "redirect:/";
    }
}
