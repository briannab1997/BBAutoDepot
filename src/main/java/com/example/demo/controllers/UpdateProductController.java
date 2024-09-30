package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UpdateProductController {
    private final ProductService productService;

    @Autowired
    public UpdateProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/updateProduct")
    public String showUpdateForm(@RequestParam("id") Long id, Model model) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);
        return "updateProductForm";
    }

    @PostMapping("/updateProduct")
    public String saveProduct(@ModelAttribute Product product, Model model) {
        if (product.getInventory() < product.getMinInventory()) {
            model.addAttribute("errorMessage", "Inventory cannot be less than the minimum inventory.");
            model.addAttribute("product", product);
            return "updateProductForm";
        }

        if (product.getInventory() > product.getMaxInventory()) {
            model.addAttribute("errorMessage", "Inventory cannot exceed the maximum inventory.");
            model.addAttribute("product", product);
            return "updateProductForm";
        }

        productService.save(product);
        return "redirect:/confirmationUpdateProduct";
    }
}
