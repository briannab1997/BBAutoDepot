package com.example.demo.controllers;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.service.OutsourcedPartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class AddOutsourcedPartController {

    private final OutsourcedPartService outsourcedPartService;

    public AddOutsourcedPartController(OutsourcedPartService outsourcedPartService) {
        this.outsourcedPartService = outsourcedPartService;
    }

    @GetMapping("/showFormAddOutPart")
    public String showFormAddOutsourcedPart(Model model) {
        OutsourcedPart outsourcedPart = new OutsourcedPart();
        model.addAttribute("outsourcedpart", outsourcedPart);
        return "OutsourcedPartForm";
    }

    @PostMapping("/saveOutsourcedPart")
    public String submitForm(@Valid @ModelAttribute("outsourcedpart") OutsourcedPart part, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "OutsourcedPartForm";
        }

        OutsourcedPart existingPart = outsourcedPartService.findById(part.getId());
        if (existingPart != null) {
            existingPart.setName(part.getName());
            existingPart.setCompanyName(part.getCompanyName());
            existingPart.setPrice(part.getPrice());
            outsourcedPartService.save(existingPart);
            return "confirmationaddpart";
        }

        outsourcedPartService.save(part);
        return "confirmationaddpart";
    }
}
