package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import com.example.demo.service.PartService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AddInhousePartController {

    private final InhousePartService inhousePartService;
    private final PartService partService;

    public AddInhousePartController(InhousePartService inhousePartService, PartService partService) {
        this.inhousePartService = inhousePartService;
        this.partService = partService;
    }

    @GetMapping("/addInhousePart")
    public String showInhousePartForm(Model model) {
        InhousePart inhousePart = new InhousePart();
        model.addAttribute("inhousepart", inhousePart);
        return "InhousePartForm";
    }

    @PostMapping("/addInhousePart")
    public String saveInhousePart(@Valid InhousePart inhousePart, BindingResult result) {
        if (inhousePart.getInventory() < inhousePart.getMinInventory()) {
            result.rejectValue("inventory", "error.inventory", "Inventory cannot be less than minimum inventory.");
        }

        if (result.hasErrors()) {
            return "InhousePartForm";
        }

        inhousePartService.save(inhousePart);
        return "redirect:/mainscreen";
    }
}
