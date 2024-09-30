package com.example.demo.controllers;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.PartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AddOutsourcedPartController {

    private final OutsourcedPartService outsourcedPartService;
    private final PartService partService;

    @Autowired
    public AddOutsourcedPartController(OutsourcedPartService outsourcedPartService, PartService partService) {
        this.outsourcedPartService = outsourcedPartService;
        this.partService = partService;
    }

    @GetMapping("/addOutsourcedPart")
    public String showForm(Model model) {
        model.addAttribute("outsourcedpart", new OutsourcedPart());
        return "OutsourcedPartForm";
    }

    @PostMapping("/addOutsourcedPart")
    public String addOutsourcedPart(@Valid @ModelAttribute("outsourcedpart") OutsourcedPart outsourcedPart, BindingResult result) {
        if (outsourcedPart.getInventory() < outsourcedPart.getMinInventory()) {
            result.rejectValue("inventory", "error.inventory", "Inventory cannot be less than minimum inventory.");
        }

        if (outsourcedPart.getMinInventory() < 0) {
            result.rejectValue("minInventory", "error.minInventory", "Minimum inventory cannot be negative.");
        }

        if (result.hasErrors()) {
            return "OutsourcedPartForm";
        }

        outsourcedPartService.save(outsourcedPart);
        return "redirect:/mainscreen";
    }
}
