package com.example.demo.controllers.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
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
}
