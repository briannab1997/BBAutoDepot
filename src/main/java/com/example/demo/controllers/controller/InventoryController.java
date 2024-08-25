package com.example.demo.controllers.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import com.example.demo.service.InventoryService;

@Controller
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/buyPart")
    public ResponseEntity<?> buyPart(@RequestParam String partName) {
        boolean success = inventoryService.buyPart(partName);
        return ResponseEntity.ok("{\"success\":" + success + "}");
    }

    @GetMapping("/showFormAddInPart")
    public String showFormAddInPart(Model model) {
        model.addAttribute("inhousepart", new InventoryService.Part("", 0.0, 0, 0, 0));
        return "InhousePartForm";
    }

    @PostMapping("/showFormAddInPart")
    public String addInhousePart(@RequestParam("name") String name, @RequestParam("price") double price,
                                 @RequestParam("inventory") int inventory, @RequestParam("minInventory") int minInventory,
                                 @RequestParam("maxInventory") int maxInventory, Model model) {
        try {
            InventoryService.Part part = new InventoryService.Part(name, price, inventory, minInventory, maxInventory);
            inventoryService.buyPart(part.getName());
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "InhousePartForm";
        }
    }

    @GetMapping("/showFormAddOutPart")
    public String showFormAddOutPart(Model model) {
        model.addAttribute("outsourcedpart", new InventoryService.Part("", 0.0, 0, 0, 0));
        return "OutsourcedPartForm";
    }

    @PostMapping("/showFormAddOutPart")
    public String addOutsourcedPart(@RequestParam("name") String name, @RequestParam("price") double price,
                                    @RequestParam("inventory") int inventory, @RequestParam("minInventory") int minInventory,
                                    @RequestParam("maxInventory") int maxInventory, Model model) {
        try {
            InventoryService.Part part = new InventoryService.Part(name, price, inventory, minInventory, maxInventory);
            inventoryService.buyPart(part.getName());
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "OutsourcedPartForm";
        }
    }
}
