package com.example.demo.controllers;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.service.OutsourcedPartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/outsourcedPart")
public class UpdateOutsourcedPartController {

    private final OutsourcedPartService outsourcedPartService;

    public UpdateOutsourcedPartController(OutsourcedPartService outsourcedPartService) {
        this.outsourcedPartService = outsourcedPartService;
    }

    @GetMapping("/update")
    public String showUpdateForm(@RequestParam("id") Long id, Model model) {
        OutsourcedPart outsourcedPart = outsourcedPartService.findById(id);
        model.addAttribute("outsourcedpart", outsourcedPart);
        return "updateOutsourcedPart";
    }

    @PostMapping("/update")
    public String updateOutsourcedPart(@ModelAttribute OutsourcedPart outsourcedPart) {
        outsourcedPartService.save(outsourcedPart);
        return "redirect:/mainscreen";
    }
}
