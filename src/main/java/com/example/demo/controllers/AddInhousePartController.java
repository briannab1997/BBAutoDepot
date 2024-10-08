package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.PartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AddInhousePartController {

    private final PartService partService;

    @Autowired
    public AddInhousePartController(PartService partService) {
        this.partService = partService;
    }

    @GetMapping("/addInhousePart")
    public String showForm(Model model) {
        model.addAttribute("inhousepart", new InhousePart());
        return "InhousePartForm";
    }

    @PostMapping("/addInhousePart")
    public String saveInhousePart(@ModelAttribute InhousePart inhousePart, RedirectAttributes redirectAttributes) {
        partService.save(inhousePart);
        return "redirect:/mainscreen";
    }
}
