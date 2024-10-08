package com.example.demo.controllers;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.service.OutsourcedPartService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AddOutsourcedPartController {

    private final OutsourcedPartService outsourcedPartService;

    public AddOutsourcedPartController(OutsourcedPartService outsourcedPartService) {
        this.outsourcedPartService = outsourcedPartService;
    }

    @GetMapping("/addOutsourcedPart")
    public String showOutsourcedPartForm(Model model) {
        model.addAttribute("outsourcedpart", new OutsourcedPart());
        return "OutsourcedPartForm";
    }

    @PostMapping("/addOutsourcedPart")
    public String saveOutsourcedPart(@Valid OutsourcedPart outsourcedPart, BindingResult result, Model model) {
        if (outsourcedPart.getInventory() <= 0) {
            result.rejectValue("inventory", "error.inventory", "Inventory must be greater than 0.");
        }
        if (outsourcedPart.getInventory() < outsourcedPart.getMinInventory()) {
            result.rejectValue("inventory", "error.inventory", "Inventory cannot be less than minimum inventory.");
        }
        if (result.hasErrors()) {
            model.addAttribute("outsourcedpart", outsourcedPart);
            return "OutsourcedPartForm";
        }
        outsourcedPartService.save(outsourcedPart);
        return "redirect:/mainscreen";
    }
}
