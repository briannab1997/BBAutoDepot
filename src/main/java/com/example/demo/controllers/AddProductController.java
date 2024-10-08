package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class AddProductController {

    private final ProductService productService;

    public AddProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/add")
    public String showFormForAdd(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        return "productForm";
    }

    @PostMapping("/add")
    public String saveProduct(@Valid @ModelAttribute Product product, BindingResult result, Model model) {
        if (product.getInventory() <= 0) {
            result.rejectValue("inventory", "error.inventory", "Inventory must be greater than 0.");
        }
        if (product.getInventory() < product.getMinInventory()) {
            result.rejectValue("inventory", "error.inventory", "Inventory cannot be less than minimum inventory.");
        }
        if (result.hasErrors()) {
            model.addAttribute("product", product);
            return "productForm";
        }
        productService.save(product);
        return "redirect:/mainscreen";
    }
}
