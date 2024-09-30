package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inhousePart")
public class UpdateInhousePartController {

    private final InhousePartService inhousePartService;

    public UpdateInhousePartController(InhousePartService inhousePartService) {
        this.inhousePartService = inhousePartService;
    }

    @GetMapping("/update")
    public String showUpdateForm(@RequestParam("id") Long id, Model model) {
        InhousePart inhousePart = inhousePartService.findById(id);
        model.addAttribute("inhousepart", inhousePart);
        return "updateInhousePart";
    }

    @PostMapping("/update")
    public String updateInhousePart(@ModelAttribute InhousePart inhousePart) {
        inhousePartService.save(inhousePart);
        return "redirect:/mainscreen";
    }
}
