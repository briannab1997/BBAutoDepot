package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.service.PartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UpdatePartController {
    private final PartService partService;

    public UpdatePartController(PartService partService) {
        this.partService = partService;
    }

    @GetMapping("/updatePart")
    public String showUpdateForm(@RequestParam("id") Long partID, Model model) {
        if (partID == null) {
            throw new IllegalArgumentException("Part ID should not be null");
        }

        Part part = partService.findById(partID);
        if (part == null) {
            throw new RuntimeException("Part not found - ID: " + partID);
        }

        model.addAttribute("part", part);
        return "updatePart";
    }

    @PostMapping("/updatePart")
    public String updatePart(@RequestParam("type") String partType,
                             @RequestParam("id") Long id,
                             @RequestParam("name") String name,
                             @RequestParam("price") double price,
                             @RequestParam("inventory") int inventory,
                             @RequestParam("minInventory") int minInventory,
                             @RequestParam("maxInventory") int maxInventory,
                             @RequestParam(value = "companyName", required = false) String companyName,
                             Model model) {

        Part part = partService.findById(id);
        if (part == null) {
            model.addAttribute("errorMessage", "Part not found - ID: " + id);
            return "updatePart";
        }

        if (inventory < minInventory) {
            model.addAttribute("errorMessage", "Inventory cannot be less than the minimum inventory.");
            model.addAttribute("part", part);
            return "updatePart";
        }

        if (inventory > maxInventory) {
            model.addAttribute("errorMessage", "Inventory cannot exceed the maximum inventory.");
            model.addAttribute("part", part);
            return "updatePart";
        }

        part.setName(name);
        part.setPrice(price);
        part.setInventory(inventory);
        part.setMinInventory(minInventory);
        part.setMaxInventory(maxInventory);

        if ("InHouse".equals(partType)) {
            InhousePart inhousePart = (InhousePart) part;
            inhousePart.setCompanyName(companyName);
        } else if ("Outsourced".equals(partType)) {
            OutsourcedPart outsourcedPart = (OutsourcedPart) part;
            outsourcedPart.setCompanyName(companyName);
        } else {
            throw new IllegalArgumentException("Invalid part type.");
        }

        partService.save(part);
        return "redirect:/confirmationUpdatePart";
    }
}
